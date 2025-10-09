package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkoutTemplateDto {
    private UUID id;
    private UUID macroCycleId;
    private String name;
    private Integer dayIndex;
    private String notes;
    private List<WorkoutTemplateExerciseDto> exercises;
}