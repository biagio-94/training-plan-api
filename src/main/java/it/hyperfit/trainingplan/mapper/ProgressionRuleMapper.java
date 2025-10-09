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

    @Mapping(source = "progressionType.id", target = "progressionTypeId")
    @Mapping(source = "params", target = "params", qualifiedByName = "stringToJsonNode")
    @Mapping(source = "conditions", target = "conditions", qualifiedByName = "stringToJsonNode")
    ProgressionRuleDto toDto(ProgressionRule progressionRule);

    @Mapping(source = "progressionTypeId", target = "progressionType.id")
    @Mapping(source = "params", target = "params", qualifiedByName = "jsonNodeToString")
    @Mapping(source = "conditions", target = "conditions", qualifiedByName = "jsonNodeToString")
    ProgressionRule toEntity(ProgressionRuleDto progressionRuleDto);

    @Named("stringToJsonNode")
    default JsonNode stringToJsonNode(String json) {
        if (json == null) {
            return null;
        }
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readTree(json);
        } catch (JsonProcessingException e) {
            return null;
        }
    }

    @Named("jsonNodeToString")
    default String jsonNodeToString(JsonNode jsonNode) {
        if (jsonNode == null) {
            return null;
        }
        return jsonNode.toString();
    }
}