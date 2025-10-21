package it.hyperfit.trainingplan.api.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AppliedProgressionDto {
    private String progressionId;
    private Map<String, Object> params;
    private List<ProgressionRuleDto> rules;
}
