package it.hyperfit.trainingplan.repository;

import it.hyperfit.trainingplan.domain.model.TrainingPlanVersion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TrainingPlanVersionRepository extends JpaRepository<TrainingPlanVersion, UUID> {
}