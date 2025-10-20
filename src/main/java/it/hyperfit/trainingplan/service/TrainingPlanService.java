package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.StartTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.StartTrainingPlanResponse;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;
import it.hyperfit.trainingplan.api.dto.TrainingPlanInfoDto;
import it.hyperfit.trainingplan.api.dto.UpdateTrainingPlanRequest;

import java.util.UUID;

public interface TrainingPlanService {

    /**
     * Creates a new training plan and its associated microcycles.
     *
     * @param request The request DTO containing the initial data.
     * @return The created TrainingPlanDto.
     */
    StartTrainingPlanResponse startTrainingPlan(StartTrainingPlanRequest request);

    /**
     * Retrieves a full training plan by its ID.
     *
     * @param trainingPlanId The UUID of the training plan.
     * @return The TrainingPlanDto.
     */
    TrainingPlanDto getTrainingPlanById(UUID trainingPlanId);

    /**
     * Deletes a training plan.
     *
     * @param trainingPlanId The UUID of the training plan to delete.
     */
    void deleteTrainingPlan(UUID trainingPlanId);

    /**
     * Updates a training plan.
     *
     * @param trainingPlanId The UUID of the training plan to update.
     * @param request The request DTO containing the data to update.
     * @return The updated TrainingPlanDto.
     */
    TrainingPlanDto patchTrainingPlan(UUID trainingPlanId, UpdateTrainingPlanRequest request);

    /**
     * Retrieves a training plan's info by its ID.
     *
     * @param trainingPlanId The UUID of the training plan.
     * @return The TrainingPlanInfoDto.
     */
    TrainingPlanInfoDto getTrainingPlanInfoById(UUID trainingPlanId);
}