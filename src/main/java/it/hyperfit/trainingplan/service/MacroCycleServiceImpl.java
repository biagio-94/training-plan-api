package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.CreateMacroCycleRequest;
import it.hyperfit.trainingplan.api.dto.MacroCycleDto;
import it.hyperfit.trainingplan.api.dto.UpdateMacroCycleRequest;
import it.hyperfit.trainingplan.domain.model.MacroCycle;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.TrainingPlanMapper;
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

    private final MacroCycleRepository macroCycleRepository;
    private final TrainingPlanRepository trainingPlanRepository;
    private final TrainingPlanMapper mapper;

    @Override
    @Transactional
    public List<MacroCycleDto> replaceMacroCycles(UUID trainingPlanId, List<CreateMacroCycleRequest> requests) {
        TrainingPlan trainingPlan = findTrainingPlanOrThrow(trainingPlanId);

        // Clear existing macrocycles and add the new ones
        trainingPlan.getMacroCycles().clear();

        List<MacroCycle> newMacroCycles = requests.stream()
                .map(mapper::toEntity)
                .peek(mc -> mc.setTrainingPlan(trainingPlan))
                .collect(Collectors.toList());

        trainingPlan.getMacroCycles().addAll(newMacroCycles);

        trainingPlanRepository.save(trainingPlan);

        return mapper.toMacroCycleDtoList(trainingPlan.getMacroCycles());
    }

    @Override
    @Transactional
    public MacroCycleDto createMacroCycle(UUID trainingPlanId, CreateMacroCycleRequest request) {
        TrainingPlan trainingPlan = findTrainingPlanOrThrow(trainingPlanId);
        MacroCycle macroCycle = mapper.toEntity(request);
        macroCycle.setTrainingPlan(trainingPlan);

        MacroCycle savedMacroCycle = macroCycleRepository.save(macroCycle);
        return mapper.toDto(savedMacroCycle);
    }

    @Override
    @Transactional
    public MacroCycleDto patchMacroCycle(UUID macroCycleId, UpdateMacroCycleRequest request) {
        MacroCycle existingMacroCycle = findMacroCycleOrThrow(macroCycleId);
        mapper.updateEntityFromRequest(request, existingMacroCycle);

        MacroCycle updatedMacroCycle = macroCycleRepository.save(existingMacroCycle);
        return mapper.toDto(updatedMacroCycle);
    }

    @Override
    @Transactional
    public void deleteMacroCycle(UUID macroCycleId) {
        if (!macroCycleRepository.existsById(macroCycleId)) {
            throw new ResourceNotFoundException("MacroCycle", "id", macroCycleId);
        }
        macroCycleRepository.deleteById(macroCycleId);
    }

    private TrainingPlan findTrainingPlanOrThrow(UUID trainingPlanId) {
        return trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId));
    }

    private MacroCycle findMacroCycleOrThrow(UUID macroCycleId) {
        return macroCycleRepository.findById(macroCycleId)
                .orElseThrow(() -> new ResourceNotFoundException("MacroCycle", "id", macroCycleId));
    }
}