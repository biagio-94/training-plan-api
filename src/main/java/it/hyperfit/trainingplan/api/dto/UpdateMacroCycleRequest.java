package it.hyperfit.trainingplan.api.dto;

import it.hyperfit.trainingplan.domain.model.enums.MacroCycleFocus;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class UpdateMacroCycleRequest {

    private String name;

    private MacroCycleFocus focus;

    @Min(value = 1, message = "startMicrocycle must be at least 1")
    private Integer startMicrocycle;

    @Min(value = 1, message = "endMicrocycle must be at least 1")
    private Integer endMicrocycle;

    private String notes;
}