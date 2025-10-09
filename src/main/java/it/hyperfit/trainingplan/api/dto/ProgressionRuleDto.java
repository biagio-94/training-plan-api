package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.Data;

import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProgressionRuleDto {

    private UUID id;

    private String progressionTypeId;

    private JsonNode params;

    private Integer startMicrocycle;

    private Integer durationMicrocycles;

    private Integer maxApplications;

    private JsonNode conditions;
}