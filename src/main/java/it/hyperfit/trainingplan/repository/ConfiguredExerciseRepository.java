package it.hyperfit.trainingplan.repository;

import it.hyperfit.trainingplan.domain.model.ConfiguredExercise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ConfiguredExerciseRepository extends JpaRepository<ConfiguredExercise, UUID> {
    List<ConfiguredExercise> findByUserId(UUID userId);
}