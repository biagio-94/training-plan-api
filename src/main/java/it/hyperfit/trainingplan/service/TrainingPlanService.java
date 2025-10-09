package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.CreateTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;

import java.util.UUID;

public interface TrainingPlanService {

    /**
     * Creates a new training plan and its associated microcycles.
     *
     * @param request The request DTO containing the initial data.
     * @return The created TrainingPlanDto.
     */
    TrainingPlanDto createTrainingPlan(CreateTrainingPlanRequest request);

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
     * Generates a preview of the training plan.
     *
     * @param trainingPlanId The UUID of the training plan.
     * @return A DTO representing the plan preview (for now, can be TrainingPlanDto).
     */
    TrainingPlanDto generatePlanPreview(UUID trainingPlanId);

    /**
     * Publishes a training plan, making it active.
     *
     * @param trainingPlanId The UUID of the training plan.
     * @return The published TrainingPlanDto.
     */
    TrainingPlanDto publishTrainingPlan(UUID trainingPlanId);
}