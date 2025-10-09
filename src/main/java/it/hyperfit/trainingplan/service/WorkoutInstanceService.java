package it.hyperfit.trainingplan.service;

import java.util.UUID;

public interface WorkoutInstanceService {

    /**
     * Generates all workout instances for a given training plan.
     * This will create concrete workouts for each microcycle based on the defined templates
     * and calculated progressions.
     *
     * @param trainingPlanId The ID of the training plan.
     */
    void generateWorkoutInstances(UUID trainingPlanId);
}