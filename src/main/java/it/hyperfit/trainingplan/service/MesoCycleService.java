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
     * @param trainingPlanId the ID of the training plan
     * @param request        the list of mesocycles to create
     * @return the list of created mesocycles
     */
    List<MesoCycleDto> replaceMesoCycles(UUID trainingPlanId, List<CreateMesoCycleRequest> request);

    /**
     * Creates a new mesocycle for a given training plan.
     *
     * @param trainingPlanId the ID of the training plan
     * @param request        the mesocycle to create
     * @return the created mesocycle
     */
    MesoCycleDto createMesoCycle(UUID trainingPlanId, CreateMesoCycleRequest request);

    /**
     * Patches an existing mesocycle.
     *
     * @param mesoCycleId the ID of the mesocycle to patch
     * @param request     the patch request
     * @return the patched mesocycle
     */
    MesoCycleDto patchMesoCycle(UUID mesoCycleId, UpdateMesoCycleRequest request);

    /**
     * Deletes a mesocycle.
     *
     * @param mesoCycleId the ID of the mesocycle to delete
     */
    void deleteMesoCycle(UUID mesoCycleId);

    /**
     * Assigns workouts to a mesocycle.
     *
     * @param mesoCycleId the ID of the mesocycle
     * @param workoutIds  the IDs of the workouts to assign
     * @return the updated mesocycle
     */
    MesoCycleDto assignWorkoutsToMesoCycle(UUID mesoCycleId, List<UUID> workoutIds);
}
