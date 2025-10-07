package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.StartTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;
import it.hyperfit.trainingplan.api.dto.UpdateTrainingPlanRequest;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import it.hyperfit.trainingplan.domain.model.enums.TrainingPlanStatus;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.TrainingPlanMapper;
import it.hyperfit.trainingplan.repository.TrainingPlanRepository;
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
    public TrainingPlan startTrainingPlan(StartTrainingPlanRequest request) {
        TrainingPlan trainingPlan = trainingPlanMapper.toEntity(request);
        trainingPlan.setStatus(TrainingPlanStatus.draft); // Set initial status
        return trainingPlanRepository.save(trainingPlan);
    }

    @Override
    @Transactional(readOnly = true)
    public TrainingPlanDto getTrainingPlanById(UUID trainingPlanId) {
        TrainingPlan trainingPlan = findTrainingPlanOrThrow(trainingPlanId);
        return trainingPlanMapper.toDto(trainingPlan);
    }

    @Override
    @Transactional
    public TrainingPlanDto patchTrainingPlan(UUID trainingPlanId, UpdateTrainingPlanRequest request) {
        TrainingPlan existingTrainingPlan = findTrainingPlanOrThrow(trainingPlanId);
        trainingPlanMapper.updateEntityFromRequest(request, existingTrainingPlan);
        TrainingPlan updatedTrainingPlan = trainingPlanRepository.save(existingTrainingPlan);
        return trainingPlanMapper.toDto(updatedTrainingPlan);
    }

    @Override
    @Transactional
    public void deleteTrainingPlan(UUID trainingPlanId) {
        if (!trainingPlanRepository.existsById(trainingPlanId)) {
            throw new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId);
        }
        trainingPlanRepository.deleteById(trainingPlanId);
    }

    private TrainingPlan findTrainingPlanOrThrow(UUID trainingPlanId) {
        return trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId));
    }
}