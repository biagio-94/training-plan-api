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

    // private final UserSettingsRepository userSettingsRepository;
    // private final UserSettingsMapper userSettingsMapper;

    @Override
    public UserSettingsDto getUserSettings(UUID userId) {
        return null;
    }

    @Override
    public UserSettingsDto updateUserSettings(UUID userId, UserSettingsDto request) {
        return null;
    }
}