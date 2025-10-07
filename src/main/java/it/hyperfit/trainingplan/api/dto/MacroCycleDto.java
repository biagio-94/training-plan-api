package it.hyperfit.trainingplan.api.dto;

import it.hyperfit.trainingplan.domain.model.enums.MacroCycleFocus;
import lombok.Data;

import java.util.UUID;

@Data
public class MacroCycleDto {
    private UUID macroCycleId;
    private UUID trainingPlanId;
    private String name;
    private MacroCycleFocus focus;
    private Integer startMicrocycle;
    private Integer endMicrocycle;
    private String notes;
}