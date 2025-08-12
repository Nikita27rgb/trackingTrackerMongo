package ru.nik.trainingtracker.dao;

import org.springframework.data.mongodb.repository.MongoRepository;
import ru.nik.trainingtracker.entity.Workout;

public interface WorkoutDAO extends MongoRepository<Workout, String> {
}
