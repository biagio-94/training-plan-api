package it.hyperfit.trainingplan.repository;

import it.hyperfit.trainingplan.domain.model.MesoCycle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MesoCycleRepository extends JpaRepository<MesoCycle, UUID> {
}