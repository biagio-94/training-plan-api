package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.UpdateWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.WorkoutDto;
import it.hyperfit.trainingplan.domain.model.Workout;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {WorkoutExerciseMapper.class})
public interface WorkoutMapper {

    @Mapping(source = "mesoCycle.trainingPlan.id", target = "trainingPlanId")
    @Mapping(source = "mesoCycle.id", target = "phaseId")
    WorkoutDto toDto(Workout workout);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "mesoCycle", ignore = true)
    void updateWorkoutFromRequest(UpdateWorkoutRequest request, @MappingTarget Workout workout);
}
