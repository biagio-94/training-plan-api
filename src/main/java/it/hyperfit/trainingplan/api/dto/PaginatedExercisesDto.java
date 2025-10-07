package it.hyperfit.trainingplan.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaginatedExercisesDto {

    private Integer page;
    private Integer pageSize;
    private Long total;
    private List<ExerciseDto> items;
}