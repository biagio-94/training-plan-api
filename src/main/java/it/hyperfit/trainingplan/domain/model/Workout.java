package it.hyperfit.trainingplan.domain.model;

import it.hyperfit.trainingplan.domain.model.MesoCycle;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@Entity
public class Workout {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String name;

    private Integer dayIndex;

    private String notes;

    @ManyToOne
    private MesoCycle mesoCycle;

    @OneToMany(mappedBy = "workout", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WorkoutExercise> exercises;
}