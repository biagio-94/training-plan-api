package it.hyperfit.trainingplan.api.dto;

import it.hyperfit.trainingplan.domain.model.enums.MesocycleFocus;
import lombok.Data;

import java.util.UUID;

@Data
public class UpdateMesoCycleRequest {

    private String name;
    private MesocycleFocus focus;
    private Integer startMicrocycle;
    private Integer endMicrocycle;
    private String notes;
}
