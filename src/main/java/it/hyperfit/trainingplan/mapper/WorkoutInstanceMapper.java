package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.WorkoutInstanceDto;
import it.hyperfit.trainingplan.domain.model.WorkoutInstance;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        uses = {WorkoutInstanceExerciseMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface WorkoutInstanceMapper {

    @Mapping(source = "workoutTemplate.name", target = "templateName")
    @Mapping(source = "workoutTemplate.dayIndex", target = "dayIndex")
    @Mapping(source = "workoutInstanceExercises", target = "exercises")
    WorkoutInstanceDto toDto(WorkoutInstance workoutInstance);
}