package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.CreateMesoCycleRequest;
import it.hyperfit.trainingplan.api.dto.MesoCycleDto;
import it.hyperfit.trainingplan.api.dto.UpdateMesoCycleRequest;
import it.hyperfit.trainingplan.domain.model.MesoCycle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MesoCycleMapper {

    @Mapping(source = "id", target = "mesoCycleId")
    @Mapping(source = "trainingPlan.id", target = "trainingPlanId")
    MesoCycleDto toDto(MesoCycle mesoCycle);

    MesoCycle toEntity(CreateMesoCycleRequest dto);

    List<MesoCycleDto> toDtoList(List<MesoCycle> mesoCycles);

    void updateEntityFromDto(UpdateMesoCycleRequest dto, @MappingTarget MesoCycle entity);

    default UUID map(Long value) {
        if (value == null) return null;
        return new UUID(0L, value);
    }

    default Long map(UUID uuid) {
        if (uuid == null) return null;
        return uuid.getLeastSignificantBits();
    }
}