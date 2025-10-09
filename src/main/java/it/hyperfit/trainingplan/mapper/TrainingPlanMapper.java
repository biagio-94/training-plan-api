package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.CreateTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        uses = {
            MacroCycleMapper.class,
            WorkoutTemplateMapper.class,
            MicrocycleMapper.class
        },
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TrainingPlanMapper {

    TrainingPlanDto toDto(TrainingPlan trainingPlan);

    TrainingPlan toEntity(CreateTrainingPlanRequest request);
}