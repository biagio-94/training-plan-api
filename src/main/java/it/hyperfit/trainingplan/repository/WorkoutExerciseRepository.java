package it.hyperfit.trainingplan.repository;

import it.hyperfit.trainingplan.domain.model.WorkoutExercise;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WorkoutExerciseRepository extends JpaRepository<WorkoutExercise, UUID> {
}
