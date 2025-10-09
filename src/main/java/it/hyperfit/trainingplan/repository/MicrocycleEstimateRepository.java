package it.hyperfit.trainingplan.repository;

import it.hyperfit.trainingplan.domain.model.MicrocycleEstimate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MicrocycleEstimateRepository extends JpaRepository<MicrocycleEstimate, UUID> {
}