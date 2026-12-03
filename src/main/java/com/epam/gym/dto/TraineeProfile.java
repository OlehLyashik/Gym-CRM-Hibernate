package com.epam.gym.dto;

import com.epam.gym.entity.Trainee;
import com.epam.gym.entity.Trainer;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public record TraineeProfile(
        Long id,
        String username,
        String firstName,
        String lastName,
        Boolean isActive,
        LocalDate dateOfBirth,
        String address,
        Set<Trainer> trainers
) {
    public static TraineeProfile from(Trainee trainee) {
        if (trainee == null) {
            return null;
        }
        List<Trainer> trainerList = trainee.getTrainers() == null
                ? List.of()
                : trainee.getTrainers().stream()
                .map(TraineeProfile::sanitizeTrainerCopy)
                .toList();

        return new TraineeProfile(
                trainee.getId(),
                trainee.getUser() != null ? trainee.getUser().getUsername() : null,
                trainee.getUser() != null ? trainee.getUser().getFirstName() : null,
                trainee.getUser() != null ? trainee.getUser().getLastName() : null,
                trainee.getUser() != null ? trainee.getUser().getIsActive() : null,
                trainee.getDateOfBirth(),
                trainee.getAddress(),
                Set.copyOf(trainerList)
        );
    }

    private static Trainer sanitizeTrainerCopy(Trainer source) {
        if (source == null) {
            return null;
        }
        Trainer copy = new Trainer();
        copy.setId(source.getId());
        copy.setSpecialization(source.getSpecialization());
        if (source.getUser() != null) {
            copy.setUser(new com.epam.gym.entity.User(
                    source.getUser().getFirstName(),
                    source.getUser().getLastName(),
                    source.getUser().getUsername(),
                    null,
                    source.getUser().getIsActive()
            ));
            copy.getUser().setId(source.getUser().getId());
        }
        return copy;
    }
}