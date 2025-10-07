package it.hyperfit.trainingplan.repository;

import it.hyperfit.trainingplan.domain.model.MacroCycle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MacroCycleRepository extends JpaRepository<MacroCycle, UUID> {
}