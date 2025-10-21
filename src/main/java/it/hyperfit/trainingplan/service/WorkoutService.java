package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.UpdateWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.WorkoutDto;

import java.util.UUID;

public interface WorkoutService {

    /**
     * Updates a workout.
     *
     * @param workoutId the ID of the workout to update
     * @param request   the update request
     * @return the updated workout
     */
    WorkoutDto updateWorkout(UUID workoutId, UpdateWorkoutRequest request);
}
