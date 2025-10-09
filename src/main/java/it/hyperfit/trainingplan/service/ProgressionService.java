package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.CreatePrescriptionRequest;
import it.hyperfit.trainingplan.api.dto.PrescriptionDto;
import it.hyperfit.trainingplan.api.dto.ProgressionTypeDto;

import java.util.List;
import java.util.UUID;

public interface ProgressionService {

    /**
     * Creates a new exercise prescription with its associated progression rules.
     *
     * @param request The request DTO containing the prescription details.
     * @return The created PrescriptionDto.
     */
    PrescriptionDto createPrescription(CreatePrescriptionRequest request);

    /**
     * Retrieves all available progression types.
     *
     * @return A list of progression type DTOs.
     */
    List<ProgressionTypeDto> getProgressionTypes();

    /**
     * Deletes a prescription.
     *
     * @param prescriptionId The ID of the prescription to delete.
     */
    void deletePrescription(UUID prescriptionId);
}