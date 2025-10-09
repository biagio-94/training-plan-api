package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.ZonedDateTime;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserSettingsDto {
    private UUID userId;
    private Integer sessionLimitMinutes;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}