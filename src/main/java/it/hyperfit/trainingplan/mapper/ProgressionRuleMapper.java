package it.hyperfit.trainingplan.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.ProgressionRuleDto;
import it.hyperfit.trainingplan.domain.model.ProgressionRule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProgressionRuleMapper {

    @Mapping(source = "conditions", target = "conditions", qualifiedByName = "stringToMap")
    @Mapping(source = "params", target = "params", qualifiedByName = "stringToProgressionParams")
    ProgressionRuleDto toDto(ProgressionRule progressionRule);

    @Mapping(target = "progressionType", ignore = true)
    @Mapping(source = "conditions", target = "conditions", qualifiedByName = "mapToString")
    @Mapping(source = "params", target = "params", qualifiedByName = "progressionParamsToString")
    ProgressionRule toEntity(ProgressionRuleDto progressionRuleDto);

    @Named("stringToMap")
    default java.util.Map<String, Object> stringToMap(String json) {
        if (json == null) {
            return null;
        }
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, new com.fasterxml.jackson.core.type.TypeReference<java.util.Map<String, Object>>() {});
        } catch (JsonProcessingException e) {
            return null;
        }
    }

    @Named("mapToString")
    default String mapToString(java.util.Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writeValueAsString(map);
        } catch (JsonProcessingException e) {
            return null;
        }
    }

    @Named("stringToProgressionParams")
    default it.hyperfit.trainingplan.api.dto.ProgressionParams stringToProgressionParams(String json) {
        if (json == null) {
            return null;
        }
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, it.hyperfit.trainingplan.api.dto.ProgressionParams.class);
        } catch (JsonProcessingException e) {
            return null;
        }
    }

    @Named("progressionParamsToString")
    default String progressionParamsToString(it.hyperfit.trainingplan.api.dto.ProgressionParams params) {
        if (params == null) {
            return null;
        }
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writeValueAsString(params);
        } catch (JsonProcessingException e) {
            return null;
        }
    }
}