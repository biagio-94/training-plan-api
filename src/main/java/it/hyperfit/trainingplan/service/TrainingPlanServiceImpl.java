package it.hyperfit.trainingplan.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.CreateTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;
import it.hyperfit.trainingplan.domain.model.Microcycle;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import it.hyperfit.trainingplan.domain.model.TrainingPlanVersion;
import it.hyperfit.trainingplan.domain.model.enums.TrainingPlanStatus;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.TrainingPlanMapper;
import it.hyperfit.trainingplan.repository.MicrocycleRepository;
import it.hyperfit.trainingplan.repository.TrainingPlanRepository;
import it.hyperfit.trainingplan.repository.TrainingPlanVersionRepository;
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
    private final TrainingPlanVersionRepository trainingPlanVersionRepository;
    private final WorkoutInstanceService workoutInstanceService;
    private final TrainingPlanMapper trainingPlanMapper;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional
    public TrainingPlanDto createTrainingPlan(CreateTrainingPlanRequest request) {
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

        return trainingPlanMapper.toDto(savedPlan);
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
    public TrainingPlanDto generatePlanPreview(UUID trainingPlanId) {
        workoutInstanceService.generateWorkoutInstances(trainingPlanId);
        return getTrainingPlanById(trainingPlanId);
    }

    @Override
    @Transactional
    public TrainingPlanDto publishTrainingPlan(UUID trainingPlanId) {
        TrainingPlan trainingPlan = findTrainingPlanOrThrow(trainingPlanId);
        trainingPlan.setStatus(TrainingPlanStatus.published);
        trainingPlan.setVersion(trainingPlan.getVersion() + 1);

        createTrainingPlanVersion(trainingPlan);

        TrainingPlan publishedPlan = trainingPlanRepository.save(trainingPlan);
        return trainingPlanMapper.toDto(publishedPlan);
    }

    private void createTrainingPlanVersion(TrainingPlan trainingPlan) {
        try {
            // First, generate the instances to ensure the snapshot is complete
            workoutInstanceService.generateWorkoutInstances(trainingPlan.getId());

            TrainingPlanDto planDto = getTrainingPlanById(trainingPlan.getId());
            String snapshotJson = objectMapper.writeValueAsString(planDto);

            TrainingPlanVersion version = TrainingPlanVersion.builder()
                .trainingPlan(trainingPlan)
                .version(trainingPlan.getVersion())
                .snapshot(snapshotJson)
                .createdBy(trainingPlan.getUpdatedBy()) // Or the current user
                .build();

            trainingPlanVersionRepository.save(version);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error creating training plan snapshot", e);
        }
    }

    private TrainingPlan findTrainingPlanOrThrow(UUID trainingPlanId) {
        return trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId));
    }
}