package it.hyperfit.trainingplan.api.dto;

import lombok.Data;

@Data
public class UpdateMesoCycleRequest {
    private String name;
    private String focus;
    private Integer startMicrocycle;
    private Integer endMicrocycle;
    private String notes;
}