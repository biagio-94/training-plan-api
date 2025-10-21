package it.hyperfit.trainingplan.api.dto;

import it.hyperfit.trainingplan.domain.model.enums.MesocycleFocus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateMesoCycleRequest {
    @NotBlank
    private String name;
    @NotNull
    private MesocycleFocus focus;
    @NotNull
    private Integer startMicrocycle;
    @NotNull
    private Integer endMicrocycle;
    private String notes;
}