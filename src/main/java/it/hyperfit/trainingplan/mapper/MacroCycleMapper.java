package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.MacroCycleDto;
import it.hyperfit.trainingplan.api.dto.PhaseDefinitionDto;
import it.hyperfit.trainingplan.domain.model.MacroCycle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MacroCycleMapper {

    @Mapping(source = "trainingPlan.id", target = "trainingPlanId")
    MacroCycleDto toDto(MacroCycle macroCycle);

    MacroCycle toEntity(PhaseDefinitionDto dto);
}