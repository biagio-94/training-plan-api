package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.CreatePrescriptionRequest;
import it.hyperfit.trainingplan.api.dto.PrescriptionDto;
import it.hyperfit.trainingplan.domain.model.ConfiguredExercise;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        uses = {ExerciseMapper.class, ProgressionRuleMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PrescriptionMapper {

    @Mapping(source = "baseExercise", target = "exercise")
    @Mapping(source = "sets", target = "setsStart")
    @Mapping(source = "reps", target = "repsStart")
    @Mapping(source = "rpe", target = "rpeStart")
    PrescriptionDto toDto(ConfiguredExercise configuredExercise);

    @Mapping(source = "exerciseId", target = "baseExercise.id")
    @Mapping(source = "setsStart", target = "sets")
    @Mapping(source = "repsStart", target = "reps")
    @Mapping(source = "rpeStart", target = "rpe")
    @Mapping(target = "progressionData", ignore = true) // This will be handled in the service
    ConfiguredExercise toEntity(CreatePrescriptionRequest request);
}