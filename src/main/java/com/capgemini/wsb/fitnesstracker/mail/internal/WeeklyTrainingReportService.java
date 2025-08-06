package com.capgemini.wsb.fitnesstracker.mail.internal;

import com.capgemini.wsb.fitnesstracker.mail.api.EmailDto;
import com.capgemini.wsb.fitnesstracker.mail.api.EmailSender;
import com.capgemini.wsb.fitnesstracker.training.api.Training;
import com.capgemini.wsb.fitnesstracker.training.api.TrainingProvider;
import com.capgemini.wsb.fitnesstracker.user.api.User;

import com.capgemini.wsb.fitnesstracker.user.api.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class WeeklyTrainingReportService {

    private final TrainingProvider trainingProvider;

    private final UserProvider userProvider;

    private final EmailSender emailSender;

    public void generateWeeklyReports(){

        List<User> allUsers = userProvider.findAllUsers();

        for (User user : allUsers) {

            List<Training> weeklyTrainings = getWeeklyTrainings(user.getId());
            sendTrainingReportByEmail(user, weeklyTrainings);
        }
    }

    private List<Training> getWeeklyTrainings(Long userId) {

        LocalDate today = LocalDate.now();
        LocalDate startOfWeek = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate endOfWeek = today.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        Iterable<Training> userTrainings = trainingProvider.findAllTrainingsByUserId(userId);

        return StreamSupport
                .stream(userTrainings.spliterator(), false)
                .filter(training -> isTrainingInWeek(training, startOfWeek, endOfWeek))
                .collect(Collectors.toList());
    }

    private boolean isTrainingInWeek(Training training, LocalDate startOfWeek, LocalDate endOfWeek) {

        LocalDateTime trainingStartTime = training.getStartTime().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        LocalDateTime trainingEndTime = training.getEndTime().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();

        return !trainingStartTime.toLocalDate().isBefore(startOfWeek) && !trainingEndTime.toLocalDate().isAfter(endOfWeek);
    }

    private void sendTrainingReportByEmail(User user, List<Training> weeklyTrainings) {

        String toAddress = user.getEmail();
        String subject = "Weekly Training Report";
        String content = generateReportContent(user, weeklyTrainings);

        EmailDto email = new EmailDto(toAddress, subject, content);
        emailSender.send(email);
    }

    private String generateReportContent(User user, List<Training> weeklyTrainings) {

        StringBuilder content = new StringBuilder();
        content.append("Hello ").append(user.getFirstName()).append(",\n\n");
        content.append("Here is your training summary for the week:\n");

        for (Training training : weeklyTrainings) {
            content.append("- ")
                    .append(training.getActivityType())
                    .append(" on ")
                    .append(training.getStartTime())
                    .append(" for ")
                    .append(training.getDistance())
                    .append(" km\n");
        }

        content.append("\nGood job!\n");
        content.append("Keep pushing!");

        return content.toString();
    }

}
