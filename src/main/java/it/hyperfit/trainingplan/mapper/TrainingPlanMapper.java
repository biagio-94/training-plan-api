package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.StartTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.StartTrainingPlanResponse;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;
import it.hyperfit.trainingplan.api.dto.TrainingPlanInfoDto;
import it.hyperfit.trainingplan.api.dto.UpdateTrainingPlanRequest;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {MesoCycleMapper.class})
public interface TrainingPlanMapper {

    TrainingPlan toEntity(StartTrainingPlanRequest request);

    @Mapping(source = "id", target = "trainingPlanId")
    StartTrainingPlanResponse toStartTrainingPlanResponse(TrainingPlan trainingPlan);

    TrainingPlanDto toDto(TrainingPlan trainingPlan);

    TrainingPlanInfoDto toInfoDto(TrainingPlan trainingPlan);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "mesoCycles", ignore = true)
    void updateEntityFromDto(UpdateTrainingPlanRequest request, @MappingTarget TrainingPlan trainingPlan);
}
