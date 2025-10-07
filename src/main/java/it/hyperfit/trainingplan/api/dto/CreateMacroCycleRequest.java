package it.hyperfit.trainingplan.api.dto;

import it.hyperfit.trainingplan.domain.model.enums.MacroCycleFocus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateMacroCycleRequest {

    @NotBlank(message = "name cannot be blank")
    private String name;

    @NotNull(message = "focus cannot be null")
    private MacroCycleFocus focus;

    @NotNull(message = "startMicrocycle cannot be null")
    @Min(value = 1, message = "startMicrocycle must be at least 1")
    private Integer startMicrocycle;

    @NotNull(message = "endMicrocycle cannot be null")
    @Min(value = 1, message = "endMicrocycle must be at least 1")
    private Integer endMicrocycle;

    private String notes;
}