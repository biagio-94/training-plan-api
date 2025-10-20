package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.StartTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;
import it.hyperfit.trainingplan.api.dto.UpdateTrainingPlanRequest;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        uses = {
            MesoCycleMapper.class
        },
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TrainingPlanMapper {

    TrainingPlanDto toDto(TrainingPlan trainingPlan);

    TrainingPlan toEntity(StartTrainingPlanRequest request);

    void updateEntityFromDto(UpdateTrainingPlanRequest dto, @MappingTarget TrainingPlan entity);
}