package ru.nik.trainingtracker.entity;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "exercises")
public class Exercise {
    private  String name;
    private  String description;

    private Workout workout;
}
