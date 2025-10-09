package it.hyperfit.trainingplan.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.ProgressionTypeDto;
import it.hyperfit.trainingplan.domain.model.ProgressionType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.Map;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProgressionTypeMapper {

    @Mapping(source = "defaultParams", target = "defaultParams", qualifiedByName = "stringToMap")
    ProgressionTypeDto toDto(ProgressionType progressionType);

    @Named("stringToMap")
    default Map<String, Object> stringToMap(String json) {
        if (json == null) {
            return null;
        }
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, Map.class);
        } catch (JsonProcessingException e) {
            return null;
        }
    }
}