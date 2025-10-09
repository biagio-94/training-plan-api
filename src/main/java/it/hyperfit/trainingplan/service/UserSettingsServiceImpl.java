package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.UserSettingsDto;
import it.hyperfit.trainingplan.domain.model.UserSettings;
import it.hyperfit.trainingplan.mapper.UserSettingsMapper;
import it.hyperfit.trainingplan.repository.UserSettingsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserSettingsServiceImpl implements UserSettingsService {

    private final UserSettingsRepository userSettingsRepository;
    private final UserSettingsMapper userSettingsMapper;

    @Override
    @Transactional
    public UserSettingsDto getUserSettings(UUID userId) {
        UserSettings settings = findOrCreateSettings(userId);
        return userSettingsMapper.toDto(settings);
    }

    @Override
    @Transactional
    public UserSettingsDto updateUserSettings(UUID userId, UserSettingsDto request) {
        UserSettings settings = findOrCreateSettings(userId);
        userSettingsMapper.updateEntityFromDto(request, settings);
        UserSettings updatedSettings = userSettingsRepository.save(settings);
        return userSettingsMapper.toDto(updatedSettings);
    }

    private UserSettings findOrCreateSettings(UUID userId) {
        return userSettingsRepository.findById(userId)
                .orElseGet(() -> {
                    UserSettings newSettings = new UserSettings();
                    newSettings.setUserId(userId);
                    return userSettingsRepository.save(newSettings);
                });
    }
}