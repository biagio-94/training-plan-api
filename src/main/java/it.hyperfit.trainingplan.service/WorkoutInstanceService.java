package it.hyperfit.trainingplan.service;

import java.util.UUID;

public interface WorkoutInstanceService {

    /**
     * Generates workout instances for a given training plan.
     *
     * @param trainingPlanId the ID of the training plan
     */
    void generateWorkoutInstances(UUID trainingPlanId);
}
