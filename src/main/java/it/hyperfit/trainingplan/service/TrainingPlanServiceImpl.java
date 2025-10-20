package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.StartTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.StartTrainingPlanResponse;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;
import it.hyperfit.trainingplan.api.dto.TrainingPlanInfoDto;
import it.hyperfit.trainingplan.api.dto.UpdateTrainingPlanRequest;
import it.hyperfit.trainingplan.domain.model.Microcycle;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import it.hyperfit.trainingplan.domain.model.TrainingPlanVersion;
import it.hyperfit.trainingplan.domain.model.enums.TrainingPlanStatus;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.TrainingPlanInfoMapper;
import it.hyperfit.trainingplan.mapper.TrainingPlanMapper;
import it.hyperfit.trainingplan.repository.MicrocycleRepository;
import it.hyperfit.trainingplan.repository.TrainingPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.IntStream;

@Service
@RequiredArgsConstructor
public class TrainingPlanServiceImpl implements TrainingPlanService {

    private final TrainingPlanRepository trainingPlanRepository;
    private final MicrocycleRepository microcycleRepository;
    private final TrainingPlanMapper trainingPlanMapper;
    private final TrainingPlanInfoMapper trainingPlanInfoMapper;

    @Override
    @Transactional
    public StartTrainingPlanResponse startTrainingPlan(StartTrainingPlanRequest request) {
        TrainingPlan trainingPlan = trainingPlanMapper.toEntity(request);
        trainingPlan.setStatus(TrainingPlanStatus.draft);

        TrainingPlan savedPlan = trainingPlanRepository.save(trainingPlan);

        List<Microcycle> microcycles = IntStream.rangeClosed(1, savedPlan.getTotalMicrocycles())
                .mapToObj(i -> Microcycle.builder()
                        .trainingPlan(savedPlan)
                        .microcycleIndex(i)
                        .build())
                .toList();

        microcycleRepository.saveAll(microcycles);
        savedPlan.setMicrocycles(new ArrayList<>(microcycles));

        return new StartTrainingPlanResponse(savedPlan.getId());
    }

    @Override
    @Transactional(readOnly = true)
    public TrainingPlanDto getTrainingPlanById(UUID trainingPlanId) {
        TrainingPlan trainingPlan = findTrainingPlanOrThrow(trainingPlanId);
        return trainingPlanMapper.toDto(trainingPlan);
    }

    @Override
    @Transactional
    public void deleteTrainingPlan(UUID trainingPlanId) {
        if (!trainingPlanRepository.existsById(trainingPlanId)) {
            throw new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId);
        }
        trainingPlanRepository.deleteById(trainingPlanId);
    }

    @Override
    @Transactional
    public TrainingPlanDto patchTrainingPlan(UUID trainingPlanId, UpdateTrainingPlanRequest request) {
        TrainingPlan trainingPlan = findTrainingPlanOrThrow(trainingPlanId);
        trainingPlanMapper.updateEntityFromDto(request, trainingPlan);
        TrainingPlan updatedPlan = trainingPlanRepository.save(trainingPlan);
        return trainingPlanMapper.toDto(updatedPlan);
    }

    private TrainingPlan findTrainingPlanOrThrow(UUID trainingPlanId) {
        return trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId));
    }

    @Override
    @Transactional(readOnly = true)
    public TrainingPlanInfoDto getTrainingPlanInfoById(UUID trainingPlanId) {
        TrainingPlan trainingPlan = findTrainingPlanOrThrow(trainingPlanId);
        return trainingPlanInfoMapper.toDto(trainingPlan);
    }
}