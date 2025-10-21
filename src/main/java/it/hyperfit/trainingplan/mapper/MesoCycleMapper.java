package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.CreateMesoCycleRequest;
import it.hyperfit.trainingplan.api.dto.MesoCycleDto;
import it.hyperfit.trainingplan.api.dto.UpdateMesoCycleRequest;
import it.hyperfit.trainingplan.domain.model.MesoCycle;
import it.hyperfit.trainingplan.domain.model.enums.MesocycleFocus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(componentModel = "spring", uses = {WorkoutMapper.class})
public interface MesoCycleMapper {

    @Mapping(source = "id", target = "mesoCycleId")
    @Mapping(source = "trainingPlan.id", target = "trainingPlanId")
    @Mapping(source = "focus", target = "focus", qualifiedByName = "mesocycleFocusToString")
    MesoCycleDto toDto(MesoCycle mesoCycle);

    @Mapping(source = "mesoCycleId", target = "id")
    @Mapping(source = "trainingPlanId", target = "trainingPlan.id")
    @Mapping(source = "focus", target = "focus", qualifiedByName = "stringToMesocycleFocus")
    @Mapping(target = "workouts", ignore = true)
    MesoCycle toEntity(MesoCycleDto mesoCycleDto);

    @Mapping(target = "workouts", ignore = true)
    MesoCycle toEntity(CreateMesoCycleRequest request);

    @Mapping(target = "workouts", ignore = true)
    void updateEntityFromDto(UpdateMesoCycleRequest request, @MappingTarget MesoCycle mesoCycle);

    @Named("mesocycleFocusToString")
    default String mesocycleFocusToString(MesocycleFocus focus) {
        return focus.name();
    }

    @Named("stringToMesocycleFocus")
    default MesocycleFocus stringToMesocycleFocus(String focus) {
        return MesocycleFocus.valueOf(focus);
    }
}