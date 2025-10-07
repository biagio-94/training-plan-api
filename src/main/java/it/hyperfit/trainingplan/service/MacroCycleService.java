package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.CreateMacroCycleRequest;
import it.hyperfit.trainingplan.api.dto.MacroCycleDto;
import it.hyperfit.trainingplan.api.dto.UpdateMacroCycleRequest;

import java.util.List;
import java.util.UUID;

public interface MacroCycleService {

    /**
     * Replaces all macrocycles for a given training plan.
     *
     * @param trainingPlanId The ID of the training plan.
     * @param requests The list of macrocycles to set.
     * @return A list of the created MacroCycle DTOs.
     */
    List<MacroCycleDto> replaceMacroCycles(UUID trainingPlanId, List<CreateMacroCycleRequest> requests);

    /**
     * Creates a single macrocycle for a training plan.
     *
     * @param trainingPlanId The ID of the training plan.
     * @param request The request DTO for creating the macrocycle.
     * @return The created MacroCycle DTO.
     */
    MacroCycleDto createMacroCycle(UUID trainingPlanId, CreateMacroCycleRequest request);

    /**
     * Partially updates a macrocycle.
     *
     * @param macroCycleId The ID of the macrocycle to update.
     * @param request The request DTO with the fields to update.
     * @return The updated MacroCycle DTO.
     */
    MacroCycleDto patchMacroCycle(UUID macroCycleId, UpdateMacroCycleRequest request);

    /**
     * Deletes a macrocycle.
     *
     * @param macroCycleId The ID of the macrocycle to delete.
     */
    void deleteMacroCycle(UUID macroCycleId);
}