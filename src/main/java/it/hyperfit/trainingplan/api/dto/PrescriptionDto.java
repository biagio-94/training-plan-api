package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PrescriptionDto {

    private UUID id;
    private ExerciseDto exercise;
    private Integer setsStart;
    private String repsStart;
    private BigDecimal rpeStart;
    private String tempo;
    private String notes;
    private List<ProgressionRuleDto> rules;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}