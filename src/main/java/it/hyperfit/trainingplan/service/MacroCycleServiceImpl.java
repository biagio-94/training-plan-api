package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.MacroCycleDto;
import it.hyperfit.trainingplan.api.dto.SetPhasesRequest;
import it.hyperfit.trainingplan.domain.model.MacroCycle;
import it.hyperfit.trainingplan.domain.model.Microcycle;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.MacroCycleMapper;
import it.hyperfit.trainingplan.repository.MacroCycleRepository;
import it.hyperfit.trainingplan.repository.TrainingPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MacroCycleServiceImpl implements MacroCycleService {

    private final TrainingPlanRepository trainingPlanRepository;
    private final MacroCycleMapper macroCycleMapper;

    @Override
    @Transactional
    public List<MacroCycleDto> setPhases(UUID trainingPlanId, SetPhasesRequest request) {
        TrainingPlan trainingPlan = trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId));

        // By clearing the list and letting orphanRemoval=true do the work,
        // we ensure old phases are deleted from the database.
        trainingPlan.getMacroCycles().clear();

        // Create new phases and add them to the plan
        List<MacroCycle> newPhases = request.getPhases().stream()
                .map(macroCycleMapper::toEntity)
                .peek(phase -> phase.setTrainingPlan(trainingPlan))
                .collect(Collectors.toList());
        trainingPlan.getMacroCycles().addAll(newPhases);

        // Associate microcycles with the new phases.
        // This relies on the new phases being part of the managed trainingPlan entity.
        associateMicrocyclesToPhases(trainingPlan);

        TrainingPlan savedPlan = trainingPlanRepository.save(trainingPlan);

        return savedPlan.getMacroCycles().stream()
                .map(macroCycleMapper::toDto)
                .collect(Collectors.toList());
    }

    private void associateMicrocyclesToPhases(TrainingPlan plan) {
        List<Microcycle> allMicrocycles = plan.getMicrocycles();

        // First, reset all existing associations
        allMicrocycles.forEach(micro -> micro.setMacroCycle(null));

        // Then, create the new associations
        for (MacroCycle phase : plan.getMacroCycles()) {
            allMicrocycles.stream()
                .filter(micro -> micro.getMicrocycleIndex() >= phase.getStartMicrocycle() &&
                                 micro.getMicrocycleIndex() <= phase.getEndMicrocycle())
                .forEach(micro -> micro.setMacroCycle(phase));
        }
    }
}