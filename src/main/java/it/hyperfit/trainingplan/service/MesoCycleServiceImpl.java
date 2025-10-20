package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.CreateMesoCycleRequest;
import it.hyperfit.trainingplan.api.dto.MesoCycleDto;
import it.hyperfit.trainingplan.api.dto.UpdateMesoCycleRequest;
import it.hyperfit.trainingplan.domain.model.MesoCycle;
import it.hyperfit.trainingplan.domain.model.Microcycle;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.MesoCycleMapper;
import it.hyperfit.trainingplan.repository.MesoCycleRepository;
import it.hyperfit.trainingplan.repository.TrainingPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MesoCycleServiceImpl implements MesoCycleService {

    private final TrainingPlanRepository trainingPlanRepository;
    private final MesoCycleRepository mesoCycleRepository;
    private final MesoCycleMapper mesoCycleMapper;

    @Override
    @Transactional
    public List<MesoCycleDto> replaceMesoCycles(UUID trainingPlanId, List<CreateMesoCycleRequest> request) {
        TrainingPlan trainingPlan = trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId));

        // By clearing the list and letting orphanRemoval=true do the work,
        // we ensure old phases are deleted from the database.
        trainingPlan.getMesoCycles().clear();

        // Create new phases and add them to the plan
        List<MesoCycle> newPhases = request.stream()
                .map(mesoCycleMapper::toEntity)
                .peek(phase -> phase.setTrainingPlan(trainingPlan))
                .collect(Collectors.toList());
        trainingPlan.getMesoCycles().addAll(newPhases);

        // Associate microcycles with the new phases.
        // This relies on the new phases being part of the managed trainingPlan entity.
        associateMicrocyclesToPhases(trainingPlan);

        TrainingPlan savedPlan = trainingPlanRepository.save(trainingPlan);

        return savedPlan.getMesoCycles().stream()
                .map(mesoCycleMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public MesoCycleDto createMesoCycle(UUID trainingPlanId, CreateMesoCycleRequest request) {
        TrainingPlan trainingPlan = trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId));
        MesoCycle mesoCycle = mesoCycleMapper.toEntity(request);
        mesoCycle.setTrainingPlan(trainingPlan);
        MesoCycle savedMesoCycle = mesoCycleRepository.save(mesoCycle);
        return mesoCycleMapper.toDto(savedMesoCycle);
    }

    @Override
    @Transactional
    public MesoCycleDto patchMesoCycle(UUID mesoCycleId, UpdateMesoCycleRequest request) {
        MesoCycle mesoCycle = mesoCycleRepository.findById(mesoCycleId)
                .orElseThrow(() -> new ResourceNotFoundException("MesoCycle", "id", mesoCycleId));
        mesoCycleMapper.updateEntityFromDto(request, mesoCycle);
        MesoCycle updatedMesoCycle = mesoCycleRepository.save(mesoCycle);
        return mesoCycleMapper.toDto(updatedMesoCycle);
    }

    @Override
    @Transactional
    public void deleteMesoCycle(UUID mesoCycleId) {
        if (!mesoCycleRepository.existsById(mesoCycleId)) {
            throw new ResourceNotFoundException("MesoCycle", "id", mesoCycleId);
        }
        mesoCycleRepository.deleteById(mesoCycleId);
    }

    private void associateMicrocyclesToPhases(TrainingPlan plan) {
        List<Microcycle> allMicrocycles = plan.getMicrocycles();

        // First, reset all existing associations
        allMicrocycles.forEach(micro -> micro.setMesoCycle(null));

        // Then, create the new associations
        for (MesoCycle phase : plan.getMesoCycles()) {
            allMicrocycles.stream()
                .filter(micro -> micro.getMicrocycleIndex() >= phase.getStartMicrocycle() &&
                                 micro.getMicrocycleIndex() <= phase.getEndMicrocycle())
                .forEach(micro -> micro.setMesoCycle(phase));
        }
    }
}