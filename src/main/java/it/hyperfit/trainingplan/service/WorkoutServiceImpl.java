package it.hyperfit.trainingplan.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.*;
import it.hyperfit.trainingplan.domain.model.*;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.TrainingPlanMapper;
import it.hyperfit.trainingplan.repository.*;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkoutServiceImpl implements WorkoutService {

    private static final Logger log = LoggerFactory.getLogger(WorkoutServiceImpl.class);

    private final WorkoutRepository workoutRepository;
    private final TrainingPlanRepository trainingPlanRepository;
    private final MacroCycleRepository macroCycleRepository;
    private final ExerciseRepository exerciseRepository;
    private final ConfiguredExerciseRepository configuredExerciseRepository;
    private final WorkoutExerciseRepository workoutExerciseRepository;
    private final TrainingPlanMapper mapper;
    private final ObjectMapper objectMapper; // For JSON conversion

    @Override
    @Transactional
    public WorkoutDto createWorkout(UUID trainingPlanId, CreateWorkoutRequest request) {
        TrainingPlan trainingPlan = findTrainingPlanOrThrow(trainingPlanId);
        Workout workout = mapper.toEntity(request);
        workout.setTrainingPlan(trainingPlan);

        if (request.getPhaseId() != null) {
            MacroCycle macroCycle = findMacroCycleOrThrow(request.getPhaseId());
            workout.setMacroCycle(macroCycle);
        }

        Workout savedWorkout = workoutRepository.save(workout);
        return mapper.toDto(savedWorkout);
    }

    @Override
    @Transactional
    public WorkoutDto patchWorkout(UUID workoutId, UpdateWorkoutRequest request) {
        Workout workout = findWorkoutOrThrow(workoutId);
        mapper.updateEntityFromRequest(request, workout);

        if (request.getPhaseId() != null) {
            MacroCycle macroCycle = findMacroCycleOrThrow(request.getPhaseId());
            workout.setMacroCycle(macroCycle);
        }

        Workout updatedWorkout = workoutRepository.save(workout);
        return mapper.toDto(updatedWorkout);
    }

    @Override
    @Transactional
    public void deleteWorkout(UUID workoutId) {
        if (!workoutRepository.existsById(workoutId)) {
            throw new ResourceNotFoundException("Workout", "id", workoutId);
        }
        workoutRepository.deleteById(workoutId);
    }

    @Override
    @Transactional
    public WorkoutDto addExercisesToWorkout(UUID workoutId, AddExercisesToWorkoutRequest request) {
        Workout workout = findWorkoutOrThrow(workoutId);

        for (NewWorkoutExerciseDto exDto : request.getExercises()) {
            Exercise baseExercise = findExerciseOrThrow(exDto.getExerciseId());
            ConfiguredExercise configuredExercise = exDto.getConfiguredExerciseId() != null ?
                findConfiguredExerciseOrThrow(UUID.fromString(exDto.getConfiguredExerciseId())) : null;

            WorkoutExercise workoutExercise = mapper.toEntity(exDto);
            workoutExercise.setWorkout(workout);
            workoutExercise.setExercise(baseExercise);
            workoutExercise.setConfiguredExercise(configuredExercise);
            workoutExercise.setProgressions(convertProgressionsToJsonFromApplied(exDto.getProgressions()));

            workout.getExercises().add(workoutExercise);
        }

        Workout updatedWorkout = workoutRepository.save(workout);
        return mapper.toDto(updatedWorkout);
    }

    @Override
    @Transactional
    public WorkoutDto updateExercisesInWorkout(UUID workoutId, UpdateExercisesInWorkoutRequest request) {
        Workout workout = findWorkoutOrThrow(workoutId);
        workout.getExercises().clear(); // Clear existing exercises

        for (WorkoutExerciseDto exDto : request.getExercises()) {
            Exercise baseExercise = findExerciseOrThrow(exDto.getExerciseId());
             ConfiguredExercise configuredExercise = exDto.getConfiguredExerciseId() != null ?
                findConfiguredExerciseOrThrow(UUID.fromString(exDto.getConfiguredExerciseId())) : null;

            WorkoutExercise workoutExercise = new WorkoutExercise(); // Create new instance
            mapper.updateEntityFromDto(exDto, workoutExercise); // Populate from DTO
            workoutExercise.setWorkout(workout);
            workoutExercise.setExercise(baseExercise);
            workoutExercise.setConfiguredExercise(configuredExercise);
            workoutExercise.setProgressions(convertProgressionsToJsonFromApplied(exDto.getProgressions()));

            workout.getExercises().add(workoutExercise);
        }

        Workout updatedWorkout = workoutRepository.save(workout);
        return mapper.toDto(updatedWorkout);
    }

    @Override
    @Transactional
    public void removeExerciseFromWorkout(UUID workoutId, UUID workoutExerciseId) {
        Workout workout = findWorkoutOrThrow(workoutId);
        WorkoutExercise exerciseToRemove = workoutExerciseRepository.findById(workoutExerciseId)
                .orElseThrow(() -> new ResourceNotFoundException("WorkoutExercise", "id", workoutExerciseId));

        if (!exerciseToRemove.getWorkout().getId().equals(workoutId)) {
            throw new IllegalArgumentException("Exercise does not belong to the specified workout.");
        }

        workout.getExercises().remove(exerciseToRemove);
        workoutRepository.save(workout);
    }

    // --- Helper methods to find entities or throw ---

    private TrainingPlan findTrainingPlanOrThrow(UUID id) {
        return trainingPlanRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", id));
    }

    private Workout findWorkoutOrThrow(UUID id) {
        return workoutRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Workout", "id", id));
    }

    private MacroCycle findMacroCycleOrThrow(UUID id) {
        return macroCycleRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("MacroCycle", "id", id));
    }

    private Exercise findExerciseOrThrow(String id) {
        return exerciseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Exercise", "id", id));
    }

    private ConfiguredExercise findConfiguredExerciseOrThrow(UUID id) {
        return configuredExerciseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("ConfiguredExercise", "id", id));
    }

    private String convertProgressionsToJsonFromApplied(List<AppliedProgressionDto> progressions) {
        if (progressions == null || progressions.isEmpty()) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(progressions);
        } catch (JsonProcessingException e) {
            log.error("Could not serialize progressions to JSON", e);
            throw new IllegalStateException("Could not serialize progressions to JSON", e);
        }
    }
}