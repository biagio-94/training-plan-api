package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.Map;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProgressionDto {
    private String id;
    private String code;
    private String title;
    private String description;
    private Map<String, Object> defaultParams;
}