package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.AddExercisesToWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.CreateWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.UpdateExercisesInWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.UpdateWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.WorkoutDto;

import java.util.UUID;

public interface WorkoutService {

    /**
     * Creates a new workout within a training plan.
     *
     * @param trainingPlanId The ID of the parent training plan.
     * @param request The request DTO for creating the workout.
     * @return The created Workout DTO.
     */
    WorkoutDto createWorkout(UUID trainingPlanId, CreateWorkoutRequest request);

    /**
     * Partially updates a workout's metadata.
     *
     * @param workoutId The ID of the workout to update.
     * @param request The request DTO with the fields to update.
     * @return The updated Workout DTO.
     */
    WorkoutDto patchWorkout(UUID workoutId, UpdateWorkoutRequest request);

    /**
     * Deletes a workout.
     *
     * @param workoutId The ID of the workout to delete.
     */
    void deleteWorkout(UUID workoutId);

    /**
     * Adds one or more exercises to a workout.
     *
     * @param workoutId The ID of the workout.
     * @param request The request DTO containing the exercises to add.
     * @return The updated Workout DTO.
     */
    WorkoutDto addExercisesToWorkout(UUID workoutId, AddExercisesToWorkoutRequest request);

    /**
     * Updates/replaces all exercises in a workout.
     *
     * @param workoutId The ID of the workout.
     * @param request The request DTO containing the full list of new exercises.
     * @return The updated Workout DTO.
     */
    WorkoutDto updateExercisesInWorkout(UUID workoutId, UpdateExercisesInWorkoutRequest request);

    /**
     * Removes a single exercise from a workout.
     *
     * @param workoutId The ID of the workout.
     * @param workoutExerciseId The ID of the workout exercise instance to remove.
     */
    void removeExerciseFromWorkout(UUID workoutId, UUID workoutExerciseId);
}