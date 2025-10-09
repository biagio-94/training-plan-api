package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.MicrocycleDto;
import it.hyperfit.trainingplan.domain.model.Microcycle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        uses = {WorkoutInstanceMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MicrocycleMapper {

    @Mapping(source = "macroCycle.id", target = "macroCycleId")
    MicrocycleDto toDto(Microcycle microcycle);
}