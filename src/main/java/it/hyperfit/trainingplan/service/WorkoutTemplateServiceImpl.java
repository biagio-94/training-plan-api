package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.AssignPrescriptionsToWorkoutTemplateRequest;
import it.hyperfit.trainingplan.api.dto.CreateWorkoutTemplateRequest;
import it.hyperfit.trainingplan.api.dto.WorkoutTemplateDto;
import it.hyperfit.trainingplan.domain.model.MesoCycle;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import it.hyperfit.trainingplan.domain.model.ConfiguredExercise;
import it.hyperfit.trainingplan.domain.model.WorkoutTemplate;
import it.hyperfit.trainingplan.domain.model.WorkoutTemplateExercise;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.WorkoutTemplateMapper;
import it.hyperfit.trainingplan.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkoutTemplateServiceImpl implements WorkoutTemplateService {

    // private final WorkoutTemplateRepository workoutTemplateRepository;
    // private final TrainingPlanRepository trainingPlanRepository;
    // private final MesoCycleRepository mesoCycleRepository;
    // private final ConfiguredExerciseRepository configuredExerciseRepository;
    // private final WorkoutTemplateExerciseRepository workoutTemplateExerciseRepository;
    // private final WorkoutTemplateMapper workoutTemplateMapper;

    @Override
    public WorkoutTemplateDto createWorkoutTemplate(CreateWorkoutTemplateRequest request) {
        return null;
    }

    @Override
    public WorkoutTemplateDto assignPrescriptionsToWorkoutTemplate(UUID workoutTemplateId, AssignPrescriptionsToWorkoutTemplateRequest request) {
        return null;
    }

    @Override
    public void deleteWorkoutTemplate(UUID workoutTemplateId) {
        // Do nothing
    }
}
