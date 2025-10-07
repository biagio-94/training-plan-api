package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.StartTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;
import it.hyperfit.trainingplan.api.dto.UpdateTrainingPlanRequest;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;

import java.util.UUID;

public interface TrainingPlanService {

    /**
     * Starts a new training plan.
     *
     * @param request The request DTO containing the initial data.
     * @return The created TrainingPlan entity.
     */
    TrainingPlan startTrainingPlan(StartTrainingPlanRequest request);

    /**
     * Retrieves a full training plan by its ID.
     *
     * @param trainingPlanId The UUID of the training plan.
     * @return The TrainingPlanDto.
     */
    TrainingPlanDto getTrainingPlanById(UUID trainingPlanId);

    /**
     * Partially updates an existing training plan.
     *
     * @param trainingPlanId The UUID of the training plan to update.
     * @param request The request DTO with the fields to update.
     * @return The updated TrainingPlanDto.
     */
    TrainingPlanDto patchTrainingPlan(UUID trainingPlanId, UpdateTrainingPlanRequest request);

    /**
     * Deletes a training plan.
     *
     * @param trainingPlanId The UUID of the training plan to delete.
     */
    void deleteTrainingPlan(UUID trainingPlanId);

    // Note: getTrainingPlanInfo and generateTrainingPlanPreview will be added later
    // to keep this step focused on the main CRUD operations.
}