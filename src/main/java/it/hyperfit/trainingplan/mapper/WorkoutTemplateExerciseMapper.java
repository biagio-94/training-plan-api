package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.WorkoutTemplateExerciseDto;
import it.hyperfit.trainingplan.domain.model.WorkoutTemplateExercise;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        uses = {ProgressionRuleMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface WorkoutTemplateExerciseMapper {

    @Mapping(source = "exercise.id", target = "exerciseId")
    @Mapping(source = "exercise.name", target = "exerciseName")
    @Mapping(target = "progressions", ignore = true) // Handled in service
    WorkoutTemplateExerciseDto toDto(WorkoutTemplateExercise workoutTemplateExercise);
}