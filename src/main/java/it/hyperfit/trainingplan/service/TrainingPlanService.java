package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.StartTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.StartTrainingPlanResponse;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;
import it.hyperfit.trainingplan.api.dto.TrainingPlanInfoDto;
import it.hyperfit.trainingplan.api.dto.UpdateTrainingPlanRequest;

import java.util.UUID;

public interface TrainingPlanService {

    /**
     * Starts a new training plan.
     *
     * @param request the request to start a new training plan
     * @return the response containing the ID of the new training plan
     */
    StartTrainingPlanResponse startTrainingPlan(StartTrainingPlanRequest request);

    /**
     * Gets a training plan by its ID.
     *
     * @param trainingPlanId the ID of the training plan to get
     * @return the training plan
     */
    TrainingPlanDto getTrainingPlanById(UUID trainingPlanId);

    /**
     * Deletes a training plan by its ID.
     *
     * @param trainingPlanId the ID of the training plan to delete
     */
    void deleteTrainingPlan(UUID trainingPlanId);

    /**
     * Patches a training plan by its ID.
     *
     * @param trainingPlanId the ID of the training plan to patch
     * @param request        the patch request
     * @return the patched training plan
     */
    TrainingPlanDto patchTrainingPlan(UUID trainingPlanId, UpdateTrainingPlanRequest request);

    /**
     * Gets the info for a training plan by its ID.
     *
     * @param trainingPlanId the ID of the training plan to get info for
     * @return the training plan info
     */
    TrainingPlanInfoDto getTrainingPlanInfoById(UUID trainingPlanId);
}
