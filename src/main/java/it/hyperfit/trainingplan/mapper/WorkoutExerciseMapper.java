package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.WorkoutExerciseDto;
import it.hyperfit.trainingplan.domain.model.WorkoutExercise;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface WorkoutExerciseMapper {

    WorkoutExerciseDto toDto(WorkoutExercise workoutExercise);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "workout", ignore = true)
    void updateWorkoutExerciseFromDto(WorkoutExerciseDto dto, @MappingTarget WorkoutExercise workoutExercise);
}
