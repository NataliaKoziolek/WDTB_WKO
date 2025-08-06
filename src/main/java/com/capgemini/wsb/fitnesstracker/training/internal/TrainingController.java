package com.capgemini.wsb.fitnesstracker.training.internal;


import com.capgemini.wsb.fitnesstracker.training.api.Training;
import com.capgemini.wsb.fitnesstracker.training.api.TrainingNotFoundException;
import com.capgemini.wsb.fitnesstracker.training.api.TrainingProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/v1/trainings")
@RequiredArgsConstructor
public class TrainingController {

    private final TrainingProvider trainingProvider;

    @PostMapping
    public ResponseEntity<Training> createTraining(@RequestBody Training training) {
        Training createdTraining = trainingProvider.createTraining(training);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTraining);
    }

    @GetMapping
    public ResponseEntity<Iterable<Training>> getAllTrainings() {
        Iterable<Training> allTrainings = trainingProvider.findAllTrainings();
        return ResponseEntity.ok(allTrainings);
    }

    @GetMapping("/{trainingId}")
    public ResponseEntity<Training> getTraining(@PathVariable Long trainingId) {
        Training training = trainingProvider.getTraining(trainingId)
                .orElseThrow(() -> new TrainingNotFoundException(trainingId));
        return ResponseEntity.ok(training);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Iterable<Training>> getTrainingsByUserId(@PathVariable Long userId) {
        Iterable<Training> userTrainings = trainingProvider.findAllTrainingsByUserId(userId);
        return ResponseEntity.ok(userTrainings);
    }

    @GetMapping("/completed")
    public ResponseEntity<List<Training>> getAllCompletedTrainings(@RequestParam String date) throws ParseException, ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date parsedDate = sdf.parse(date);
        List<Training> completedTrainings = trainingProvider.findAllCompletedTrainingsAfterDate(parsedDate);
        return ResponseEntity.ok(completedTrainings);
    }

    @GetMapping("/activity/{activityType}")
    public ResponseEntity<List<Training>> getTrainingsByActivityType(@PathVariable ActivityType activityType) {
        List<Training> trainingsByActivityType = trainingProvider.findAllTrainingsByActivityType(activityType);
        return ResponseEntity.ok(trainingsByActivityType);
    }

    @PostMapping("/{trainingId}/distance")
    public ResponseEntity<Training> updateTrainingDistance(@PathVariable Long trainingId, @RequestBody double newDistance) {

        Training training = trainingProvider.getTraining(trainingId)
                .orElseThrow(() -> new TrainingNotFoundException(trainingId));

        training.setDistance(newDistance);
        Training updatedTraining = trainingProvider.updateTrainingDistance(trainingId, newDistance);

        return ResponseEntity.ok(updatedTraining);
    }

}
