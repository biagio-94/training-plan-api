package it.hyperfit.trainingplan.repository;

import it.hyperfit.trainingplan.domain.model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WorkoutRepository extends JpaRepository<Workout, UUID> {
}