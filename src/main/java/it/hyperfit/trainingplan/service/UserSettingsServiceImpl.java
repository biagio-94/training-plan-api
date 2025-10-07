package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.UserSettingsDto;
import it.hyperfit.trainingplan.domain.model.UserSettings;
import it.hyperfit.trainingplan.mapper.TrainingPlanMapper;
import it.hyperfit.trainingplan.repository.UserSettingsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserSettingsServiceImpl implements UserSettingsService {

    private final UserSettingsRepository userSettingsRepository;
    private final TrainingPlanMapper mapper;

    @Override
    @Transactional
    public UserSettingsDto getUserSettings(UUID userId) {
        UserSettings settings = findOrCreateSettings(userId);
        return mapper.toDto(settings);
    }

    @Override
    @Transactional
    public UserSettingsDto updateUserSettings(UUID userId, UserSettingsDto request) {
        UserSettings settings = findOrCreateSettings(userId);
        mapper.updateEntityFromDto(request, settings);
        UserSettings updatedSettings = userSettingsRepository.save(settings);
        return mapper.toDto(updatedSettings);
    }

    /**
     * Finds settings for a user or creates a new default instance if none exists.
     * This avoids null checks in the calling code.
     */
    private UserSettings findOrCreateSettings(UUID userId) {
        return userSettingsRepository.findById(userId)
                .orElseGet(() -> {
                    UserSettings newSettings = new UserSettings();
                    newSettings.setUserId(userId);
                    // Set default values here if needed, e.g.,
                    // newSettings.setSessionLimitMinutes(60);
                    return userSettingsRepository.save(newSettings);
                });
    }
}