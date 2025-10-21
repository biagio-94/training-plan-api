package it.hyperfit.trainingplan.service.impl;

import it.hyperfit.trainingplan.api.dto.StartTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.StartTrainingPlanResponse;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;
import it.hyperfit.trainingplan.api.dto.TrainingPlanInfoDto;
import it.hyperfit.trainingplan.api.dto.UpdateTrainingPlanRequest;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.TrainingPlanMapper;
import it.hyperfit.trainingplan.repository.TrainingPlanRepository;
import it.hyperfit.trainingplan.service.TrainingPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TrainingPlanServiceImpl implements TrainingPlanService {

    private final TrainingPlanRepository trainingPlanRepository;
    private final TrainingPlanMapper trainingPlanMapper;

    @Override
    @Transactional
    public StartTrainingPlanResponse startTrainingPlan(StartTrainingPlanRequest request) {
        TrainingPlan trainingPlan = trainingPlanMapper.toEntity(request);
        TrainingPlan savedTrainingPlan = trainingPlanRepository.save(trainingPlan);
        return trainingPlanMapper.toStartTrainingPlanResponse(savedTrainingPlan);
    }

    @Override
    @Transactional(readOnly = true)
    public TrainingPlanDto getTrainingPlanById(UUID trainingPlanId) {
        TrainingPlan trainingPlan = trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId));
        return trainingPlanMapper.toDto(trainingPlan);
    }

    @Override
    @Transactional
    public void deleteTrainingPlan(UUID trainingPlanId) {
        trainingPlanRepository.deleteById(trainingPlanId);
    }

    @Override
    @Transactional
    public TrainingPlanDto patchTrainingPlan(UUID trainingPlanId, UpdateTrainingPlanRequest request) {
        TrainingPlan trainingPlan = trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId));

        trainingPlanMapper.updateEntityFromDto(request, trainingPlan);

        TrainingPlan updatedTrainingPlan = trainingPlanRepository.save(trainingPlan);

        return trainingPlanMapper.toDto(updatedTrainingPlan);
    }

    @Override
    @Transactional(readOnly = true)
    public TrainingPlanInfoDto getTrainingPlanInfoById(UUID trainingPlanId) {
        TrainingPlan trainingPlan = trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId));
        return trainingPlanMapper.toInfoDto(trainingPlan);
    }
}
