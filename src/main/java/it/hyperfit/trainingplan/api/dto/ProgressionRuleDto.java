package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import it.hyperfit.trainingplan.domain.model.enums.ProgressionRuleType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProgressionRuleDto {

    private String id;

    @NotNull
    private ProgressionRuleType type;

    @NotNull
    private Double change;

    @NotNull
    private Integer freq;

    private Integer startMC;
    private Integer duration;
    private Integer repeat;
    private Integer maxApplications;
    private Object conditions; // Generic object for flexible conditions
    private String note;
}