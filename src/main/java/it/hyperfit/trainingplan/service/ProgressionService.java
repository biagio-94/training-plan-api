package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.ProgressionDto;

import java.util.List;

public interface ProgressionService {

    /**
     * Retrieves all available progression types.
     *
     * @param locale The locale for localization (currently not used, but available for future extension).
     * @return A list of progression DTOs.
     */
    List<ProgressionDto> getProgressionTypes(String locale);
}