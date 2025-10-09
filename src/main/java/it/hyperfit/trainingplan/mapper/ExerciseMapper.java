package it.hyperfit.trainingplan.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.ExerciseDto;
import it.hyperfit.trainingplan.domain.model.Exercise;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExerciseMapper {

    @Mapping(source = "muscleDistribution", target = "muscleDistribution", qualifiedByName = "stringToJsonNode")
    @Mapping(source = "progressionData", target = "progressionData", qualifiedByName = "stringToJsonNode")
    ExerciseDto toDto(Exercise exercise);

    @Mapping(source = "muscleDistribution", target = "muscleDistribution", qualifiedByName = "jsonNodeToString")
    @Mapping(source = "progressionData", target = "progressionData", qualifiedByName = "jsonNodeToString")
    Exercise toEntity(ExerciseDto exerciseDto);

    @Named("stringToJsonNode")
    default JsonNode stringToJsonNode(String json) {
        if (json == null) {
            return null;
        }
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readTree(json);
        } catch (JsonProcessingException e) {
            // Log error or handle it as per application's needs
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