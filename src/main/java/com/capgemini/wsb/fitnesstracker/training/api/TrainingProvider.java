package com.capgemini.wsb.fitnesstracker.training.api;

import com.capgemini.wsb.fitnesstracker.training.internal.ActivityType;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface TrainingProvider {

    /**
     * Retrieves a training based on their ID.
     * If the user with given ID is not found, then {@link Optional#empty()} will be returned.
     *
     * @param trainingId id of the training to be searched
     * @return An {@link Optional} containing the located Training, or {@link Optional#empty()} if not found
     */
    Optional<Training> getTraining(Long trainingId);

    /**
     *
     * Creates a new training
     *
     * @param training the training to create
     * @return created training
     */
    Training createTraining(Training training);

    /**
     *
     * Retrieves  all trainings
     *
     * @return a list of all trainings
     */
    Iterable<Training> findAllTrainings();

    /**
     *
     * Retrieves all trainings for a specific user
     *
     * @param userId of the specified user
     * @return an {@link Iterable} containing all trainings for the specified user
     */
    Iterable<Training> findAllTrainingsByUserId(Long userId);

    /**
     *
     * Retrieves all completed trainings after specified date
     *
     * @param date  after which trainings should be retrieved
     * @return a list of trainings completed after the specified date
     */
    List<Training> findAllCompletedTrainingsAfterDate(Date date);

    /**
     *
     * Retrieves all trainings of specified activity type
     *
     * @param activityType the type of activity to filter trainings by
     * @return a list of trainings matching the specified activity type
     */
    List<Training> findAllTrainingsByActivityType(ActivityType activityType);


    /**
     *
     * Updates the distance of training using its id
     *
     * @param trainingId the id of the training to update
     * @param newDistance the new distance for training
     * @return the updated training with updated distance
     */
    Training updateTrainingDistance(Long trainingId, double newDistance);


}
