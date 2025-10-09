package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.WorkoutTemplateDto;
import it.hyperfit.trainingplan.domain.model.WorkoutTemplate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        uses = {WorkoutTemplateExerciseMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface WorkoutTemplateMapper {

    @Mapping(source = "macroCycle.id", target = "macroCycleId")
    @Mapping(source = "workoutTemplateExercises", target = "exercises")
    WorkoutTemplateDto toDto(WorkoutTemplate workoutTemplate);
}