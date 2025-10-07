package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AppliedProgressionDto {

    @NotBlank
    private String progressionId;

    private Map<String, Object> params;

    private List<ProgressionRuleDto> rules;
}