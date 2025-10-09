package it.hyperfit.trainingplan.api.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class AssignPrescriptionsToWorkoutTemplateRequest {

    @NotNull
    private List<UUID> prescriptionIds;
}