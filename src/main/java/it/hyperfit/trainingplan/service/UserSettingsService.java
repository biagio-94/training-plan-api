package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.UserSettingsDto;

import java.util.UUID;

public interface UserSettingsService {

    /**
     * Retrieves the settings for a specific user.
     *
     * @param userId The ID of the user.
     * @return The user's settings DTO.
     */
    UserSettingsDto getUserSettings(UUID userId);

    /**
     * Updates the settings for a specific user.
     *
     * @param userId The ID of the user.
     * @param request The request DTO with the new settings.
     * @return The updated user's settings DTO.
     */
    UserSettingsDto updateUserSettings(UUID userId, UserSettingsDto request);
}