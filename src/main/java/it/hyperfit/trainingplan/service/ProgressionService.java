package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.CreatePrescriptionRequest;
import it.hyperfit.trainingplan.api.dto.PrescriptionDto;
import it.hyperfit.trainingplan.api.dto.ProgressionTypeDto;

import java.util.List;
import java.util.UUID;

public interface ProgressionService {
    PrescriptionDto createPrescription(CreatePrescriptionRequest request);
    List<ProgressionTypeDto> getProgressionTypes();
    void deletePrescription(UUID prescriptionId);
}
