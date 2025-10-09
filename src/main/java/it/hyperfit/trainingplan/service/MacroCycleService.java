package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.MacroCycleDto;
import it.hyperfit.trainingplan.api.dto.SetPhasesRequest;

import java.util.List;
import java.util.UUID;

public interface MacroCycleService {

    /**
     * Sets (replaces) all phases (macrocycles) for a given training plan.
     * This operation will delete existing phases and create new ones based on the request.
     * It will also associate the corresponding microcycles with the new phases.
     *
     * @param trainingPlanId The ID of the training plan.
     * @param request The request containing the list of phases to set.
     * @return A list of the created MacroCycle DTOs.
     */
    List<MacroCycleDto> setPhases(UUID trainingPlanId, SetPhasesRequest request);
}