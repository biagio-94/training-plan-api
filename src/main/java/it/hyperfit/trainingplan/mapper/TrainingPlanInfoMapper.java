package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.TrainingPlanInfoDto;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TrainingPlanInfoMapper {

    @Mapping(source = "id", target = "trainingPlanId")
    TrainingPlanInfoDto toDto(TrainingPlan trainingPlan);
}
