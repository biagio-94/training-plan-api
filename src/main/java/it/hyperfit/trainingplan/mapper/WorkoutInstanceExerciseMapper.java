package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.WorkoutInstanceExerciseDto;
import it.hyperfit.trainingplan.domain.model.WorkoutInstanceExercise;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface WorkoutInstanceExerciseMapper {

    @Mapping(source = "exercise.id", target = "exerciseId")
    @Mapping(source = "exercise.name", target = "exerciseName")
    WorkoutInstanceExerciseDto toDto(WorkoutInstanceExercise workoutInstanceExercise);
}