package ru.nik.trainingtracker.entity;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@Document(collection = "workouts")
public class Workout {
      private LocalDate date;
}
