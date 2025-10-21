package it.hyperfit.trainingplan.api.dto;

import lombok.Data;

import java.util.Map;

@Data
public class ProgressionRuleDto {
    private String id;
    private String progressionTypeId;
    private String type;
    private ProgressionParams params;
    private Double change;
    private Integer freq;
    private Integer startMC;
    private Integer duration;
    private Integer repeat;
    private Integer maxApplications;
    private Map<String, Object> conditions;
    private String note;
}
