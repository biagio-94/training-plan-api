package it.hyperfit.trainingplan.api.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class MesoCycleDto {
    private UUID mesoCycleId;
    private UUID trainingPlanId;
    private String name;
    private String focus;
    private Integer startMicrocycle;
    private Integer endMicrocycle;
    private String notes;
}