package com.capgemini.wsb.fitnesstracker.training.internal;

import com.capgemini.wsb.fitnesstracker.training.api.Training;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

interface TrainingRepository extends JpaRepository<Training, Long> {

    /**
     *
     * Finds all trainings associated with a specified user ID
     *
     * @param userId the id of the user whose trainings needs be retrieved
     * @return a list of trainings connected with the specified user ID
     */
    List<Training> findByUserId(Long userId);

    /**
     *
     * Finds all trainings that were completed after a specified date
     *
     * @param date after which trainings should be retrieved
     * @return a list of trainings completed after the specified date
     */
    List<Training> findByEndTimeAfter(Date date);

    /**
     *
     * Finds all trainings of a specified activity type
     *
     * @param activityType the type of activity to filter trainings by
     * @return a list of trainings matching the specified activity type
     */
    List<Training> findByActivityType(ActivityType activityType);
}
