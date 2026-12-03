package com.epam.gym.dto;

import com.epam.gym.entity.Trainer;
import com.epam.gym.entity.TrainingType;

public record TrainerProfile(
        Long id,
        String username,
        String firstName,
        String lastName,
        Boolean isActive,
        TrainingType specialization
) {
    public static TrainerProfile from(Trainer trainer) {
        if (trainer == null) {
            return null;
        }
        return new TrainerProfile(
                trainer.getId(),
                trainer.getUser() != null ? trainer.getUser().getUsername() : null,
                trainer.getUser() != null ? trainer.getUser().getFirstName() : null,
                trainer.getUser() != null ? trainer.getUser().getLastName() : null,
                trainer.getUser() != null ? trainer.getUser().getIsActive() : null,
                trainer.getSpecialization()
        );
    }
}