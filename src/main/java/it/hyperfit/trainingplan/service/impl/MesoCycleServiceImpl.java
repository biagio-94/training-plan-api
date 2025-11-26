package it.hyperfit.trainingplan.service.impl;

import it.hyperfit.trainingplan.service.MesoCycleService;
import it.hyperfit.trainingplan.api.dto.CreateMesoCycleRequest;
import it.hyperfit.trainingplan.api.dto.MesoCycleDto;
import it.hyperfit.trainingplan.api.dto.UpdateMesoCycleRequest;
import it.hyperfit.trainingplan.domain.model.MesoCycle;
import it.hyperfit.trainingplan.domain.model.Workout;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.MesoCycleMapper;
import it.hyperfit.trainingplan.repository.MesoCycleRepository;
import it.hyperfit.trainingplan.repository.TrainingPlanRepository;
import it.hyperfit.trainingplan.repository.WorkoutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MesoCycleServiceImpl implements MesoCycleService {

    // private final MesoCycleRepository mesoCycleRepository;
    // private final WorkoutRepository workoutRepository;
    // private final TrainingPlanRepository trainingPlanRepository;
    // private final MesoCycleMapper mesoCycleMapper;

    @Override
    public List<MesoCycleDto> replaceMesoCycles(UUID trainingPlanId, List<CreateMesoCycleRequest> request) {
        return null;
    }

    @Override
    public MesoCycleDto createMesoCycle(UUID trainingPlanId, CreateMesoCycleRequest request) {
        return null;
    }

    @Override
    public MesoCycleDto patchMesoCycle(UUID mesoCycleId, UpdateMesoCycleRequest request) {
        return null;
    }

    @Override
    public void deleteMesoCycle(UUID mesoCycleId) {
        // Do nothing
    }

    @Override
    public MesoCycleDto assignWorkoutsToMesoCycle(UUID mesoCycleId, List<UUID> workoutIds) {
        return null;
    }
}