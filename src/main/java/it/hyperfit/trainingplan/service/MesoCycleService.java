package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.CreateMesoCycleRequest;
import it.hyperfit.trainingplan.api.dto.MesoCycleDto;
import it.hyperfit.trainingplan.api.dto.UpdateMesoCycleRequest;

import java.util.List;
import java.util.UUID;

public interface MesoCycleService {

    /**
     * Replaces all mesocycles for a given training plan.
     *
     * @param trainingPlanId The ID of the training plan.
     * @param request The request containing the list of mesocycles to set.
     * @return A list of the created MesoCycle DTOs.
     */
    List<MesoCycleDto> replaceMesoCycles(UUID trainingPlanId, List<CreateMesoCycleRequest> request);

    /**
     * Creates a new mesocycle for a given training plan.
     *
     * @param trainingPlanId The ID of the training plan.
     * @param request The request containing the mesocycle data.
     * @return The created MesoCycle DTO.
     */
    MesoCycleDto createMesoCycle(UUID trainingPlanId, CreateMesoCycleRequest request);

    /**
     * Updates a mesocycle.
     *
     * @param mesoCycleId The ID of the mesocycle to update.
     * @param request The request containing the data to update.
     * @return The updated MesoCycle DTO.
     */
    MesoCycleDto patchMesoCycle(UUID mesoCycleId, UpdateMesoCycleRequest request);

    /**
     * Deletes a mesocycle.
     *
     * @param mesoCycleId The ID of the mesocycle to delete.
     */
    void deleteMesoCycle(UUID mesoCycleId);
}