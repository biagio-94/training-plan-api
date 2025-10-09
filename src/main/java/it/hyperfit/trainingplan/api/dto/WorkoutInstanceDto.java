package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkoutInstanceDto {
    private UUID id;
    private String templateName;
    private Integer dayIndex;
    private LocalDate scheduledDate;
    private List<WorkoutInstanceExerciseDto> exercises;
}