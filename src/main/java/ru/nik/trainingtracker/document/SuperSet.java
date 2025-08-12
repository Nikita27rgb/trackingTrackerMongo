package ru.nik.trainingtracker.entity;

import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "superSets")
public class SuperSet {
    private Integer repetitions;
    private Workout workout;
    private List<Exercise> exercises;

}
