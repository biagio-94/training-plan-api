package it.hyperfit.trainingplan.repository;

import it.hyperfit.trainingplan.domain.model.MesoCycle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MesoCycleRepository extends JpaRepository<MesoCycle, UUID> {
    void deleteByTrainingPlanId(UUID trainingPlanId);
}