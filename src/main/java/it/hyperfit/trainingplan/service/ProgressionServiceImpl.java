package it.hyperfit.trainingplan.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.ProgressionDto;
import it.hyperfit.trainingplan.domain.model.ProgressionType;
import it.hyperfit.trainingplan.mapper.TrainingPlanMapper;
import it.hyperfit.trainingplan.repository.ProgressionTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProgressionServiceImpl implements ProgressionService {

    private final ProgressionTypeRepository progressionTypeRepository;
    private final TrainingPlanMapper mapper;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ProgressionDto> getProgressionTypes(String locale) {
        // The 'locale' parameter is ignored for now but can be used for future localization.
        List<ProgressionType> progressionTypes = progressionTypeRepository.findAll();
        List<ProgressionDto> dtos = mapper.toProgressionDtoList(progressionTypes);

        // Manually deserialize the defaultParams JSON field for each DTO
        for (int i = 0; i < progressionTypes.size(); i++) {
            ProgressionType entity = progressionTypes.get(i);
            ProgressionDto dto = dtos.get(i);
            dto.setDefaultParams(deserializeDefaultParams(entity.getDefaultParams()));
        }

        return dtos;
    }

    private Map<String, Object> deserializeDefaultParams(String json) {
        if (json == null || json.isBlank()) {
            return null;
        }
        try {
            return objectMapper.readValue(json, new TypeReference<>() {});
        } catch (IOException e) {
            // In a real app, log this error
            return null;
        }
    }
}