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

    private final MesoCycleRepository mesoCycleRepository;
    private final WorkoutRepository workoutRepository;
    private final TrainingPlanRepository trainingPlanRepository;
    private final MesoCycleMapper mesoCycleMapper;

    @Transactional
    public List<MesoCycleDto> replaceMesoCycles(UUID trainingPlanId, List<CreateMesoCycleRequest> request) {
        TrainingPlan trainingPlan = trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan not found with id: " + trainingPlanId));

        mesoCycleRepository.deleteByTrainingPlanId(trainingPlanId);

        List<MesoCycle> mesoCycles = request.stream()
                .map(mesoCycleMapper::toEntity)
                .peek(mesoCycle -> mesoCycle.setTrainingPlan(trainingPlan))
                .collect(Collectors.toList());

        mesoCycleRepository.saveAll(mesoCycles);

        return mesoCycles.stream()
                .map(mesoCycleMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public MesoCycleDto createMesoCycle(UUID trainingPlanId, CreateMesoCycleRequest request) {
        TrainingPlan trainingPlan = trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan not found with id: " + trainingPlanId));

        MesoCycle mesoCycle = mesoCycleMapper.toEntity(request);
        mesoCycle.setTrainingPlan(trainingPlan);

        MesoCycle savedMesoCycle = mesoCycleRepository.save(mesoCycle);
        return mesoCycleMapper.toDto(savedMesoCycle);
    }

    @Transactional
    public MesoCycleDto patchMesoCycle(UUID mesoCycleId, UpdateMesoCycleRequest request) {
        MesoCycle mesoCycle = mesoCycleRepository.findById(mesoCycleId)
                .orElseThrow(() -> new ResourceNotFoundException("MesoCycle not found with id: " + mesoCycleId));

        mesoCycleMapper.updateEntityFromDto(request, mesoCycle);

        MesoCycle updatedMesoCycle = mesoCycleRepository.save(mesoCycle);
        return mesoCycleMapper.toDto(updatedMesoCycle);
    }

    @Transactional
    public void deleteMesoCycle(UUID mesoCycleId) {
        mesoCycleRepository.deleteById(mesoCycleId);
    }

    @Transactional
    public MesoCycleDto assignWorkoutsToMesoCycle(UUID mesoCycleId, List<UUID> workoutIds) {
        MesoCycle mesoCycle = mesoCycleRepository.findById(mesoCycleId)
                .orElseThrow(() -> new ResourceNotFoundException("MesoCycle not found with id: " + mesoCycleId));

        List<Workout> workouts = workoutRepository.findAllById(workoutIds);
        workouts.forEach(workout -> workout.setMesoCycle(mesoCycle));

        mesoCycle.getWorkouts().clear();
        mesoCycle.getWorkouts().addAll(workouts);

        MesoCycle updatedMesoCycle = mesoCycleRepository.save(mesoCycle);
        return mesoCycleMapper.toDto(updatedMesoCycle);
    }
}