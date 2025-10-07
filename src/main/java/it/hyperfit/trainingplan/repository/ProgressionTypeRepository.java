package it.hyperfit.trainingplan.repository;

import it.hyperfit.trainingplan.domain.model.ProgressionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProgressionTypeRepository extends JpaRepository<ProgressionType, String> {
}