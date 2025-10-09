package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.UserSettingsDto;
import it.hyperfit.trainingplan.domain.model.UserSettings;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserSettingsMapper {

    UserSettingsDto toDto(UserSettings userSettings);

    void updateEntityFromDto(UserSettingsDto dto, @MappingTarget UserSettings entity);
}