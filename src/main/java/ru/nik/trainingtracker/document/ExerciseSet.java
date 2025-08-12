package ru.nik.trainingtracker.entity;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "exerciseSets")
public class ExerciseSet {
    private int repetitions;
    private Double weight;

    private Exercise exercise;
}
