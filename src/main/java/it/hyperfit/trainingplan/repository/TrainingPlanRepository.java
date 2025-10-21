package it.hyperfit.trainingplan.repository;

import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TrainingPlanRepository extends JpaRepository<TrainingPlan, UUID> {
}