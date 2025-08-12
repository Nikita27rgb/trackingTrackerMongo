package ru.nik.trainingtracker.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.nik.trainingtracker.document.Exercise;
import ru.nik.trainingtracker.repository.ExerciseDAO;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExerciseService {
    private final ExerciseDAO exerciseDAO;

    public Exercise create(Exercise exercise){
       return exerciseDAO.save(exercise);
    }

    public List<Exercise> getAllByWorkout(String workoutId){
        return exerciseDAO.findByWorkoutId(workoutId);
    }
}
