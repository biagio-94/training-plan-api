package it.hyperfit.trainingplan.api.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProgressionParams {
    private Integer sets;
    private String reps;
    private BigDecimal rpe;
    private Double change;
    private Integer freq;
    private Integer duration;
    private Integer repeat;
    private Integer maxApplications;
}
