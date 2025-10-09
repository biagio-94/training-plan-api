package it.hyperfit.trainingplan.repository;

import it.hyperfit.trainingplan.domain.model.WorkoutInstance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface WorkoutInstanceRepository extends JpaRepository<WorkoutInstance, UUID> {

    @Query("SELECT wi FROM WorkoutInstance wi JOIN wi.microcycle m WHERE m.trainingPlan.id = :trainingPlanId")
    List<WorkoutInstance> findAllByTrainingPlanId(@Param("trainingPlanId") UUID trainingPlanId);
}