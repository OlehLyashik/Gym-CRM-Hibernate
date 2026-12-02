package com.epam.gym;

import com.epam.gym.config.HibernateConfig;
import com.epam.gym.entity.Trainee;
import com.epam.gym.entity.Trainer;
import com.epam.gym.entity.Training;
import com.epam.gym.facade.GymFacade;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(HibernateConfig.class)) {
            GymFacade facade = context.getBean(GymFacade.class);

            Trainer trainer = facade.createTrainer("John", "Doe", 1L);
            log.info("Created Trainer with username: {}", trainer.getUser().getUsername());

            Trainee trainee = facade.createTrainee("Oleh", "Liashyk", LocalDate.of(1992, 1, 1), "Varash");
            log.info("Created Trainee with username: {}", trainee.getUser().getUsername());

            Training training = facade.addTraining(
                    trainee.getUser().getUsername(),
                    trainee.getUser().getPassword(),
                    false,
                    trainee.getUser().getUsername(),
                    trainer.getUser().getUsername(),
                    "First Workout",
                    1L,
                    LocalDate.now(),
                    60
            );
            log.info("Created Training with ID: {}", training.getId());
        }
    }
}
