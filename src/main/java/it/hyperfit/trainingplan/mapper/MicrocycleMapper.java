package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.MicrocycleDto;
import it.hyperfit.trainingplan.domain.model.Microcycle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MicrocycleMapper {

    @Mapping(source = "trainingPlan.id", target = "trainingPlanId")
    @Mapping(source = "mesoCycle.id", target = "mesoCycleId")
    MicrocycleDto toDto(Microcycle microcycle);
}
