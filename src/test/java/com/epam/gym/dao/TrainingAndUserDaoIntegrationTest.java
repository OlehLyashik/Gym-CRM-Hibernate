package com.epam.gym.dao;

import com.epam.gym.config.HibernateConfig;
import com.epam.gym.entity.*;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@EnabledIfSystemProperty(named = "run.db.tests", matches = "true")
class TrainingAndUserDaoIntegrationTest {

    private static AnnotationConfigApplicationContext context;
    private static SessionFactory sessionFactory;
    private static TransactionTemplate transactionTemplate;
    private static TraineeDao traineeDao;
    private static TrainerDao trainerDao;
    private static TrainingDao trainingDao;
    private static TrainingTypeDao trainingTypeDao;
    private static UserDao userDao;

    @BeforeAll
    static void setUpContext() {
        context = new AnnotationConfigApplicationContext(HibernateConfig.class);
        sessionFactory = context.getBean(SessionFactory.class);
        transactionTemplate = new TransactionTemplate(context.getBean(PlatformTransactionManager.class));
        traineeDao = context.getBean(TraineeDao.class);
        trainerDao = context.getBean(TrainerDao.class);
        trainingDao = context.getBean(TrainingDao.class);
        trainingTypeDao = context.getBean(TrainingTypeDao.class);
        userDao = context.getBean(UserDao.class);
    }

    @AfterAll
    static void tearDownContext() {
        if (context != null) {
            context.close();
        }
    }

    @Test
    void shouldTestTrainingAndUserDaoCriteriaAndQueries() {
        transactionTemplate.executeWithoutResult(status -> {
            status.setRollbackOnly();

            String suffix = UUID.randomUUID().toString().substring(0, 6);
            String trainerUsername = "Criteria.Trainer." + suffix;
            String traineeUsername = "Criteria.Trainee." + suffix;

            TrainingType type = trainingTypeDao.findAll().stream().findFirst().orElseThrow();

            Trainer trainer = new Trainer();
            trainer.setUser(new User("Criteria", "Trainer", trainerUsername, "pass123456", true));
            trainer.setSpecialization(type);
            trainerDao.save(trainer);

            Trainee trainee = new Trainee();
            trainee.setUser(new User("Criteria", "Trainee", traineeUsername, "pass123456", true));
            trainee.setDateOfBirth(LocalDate.of(1992, 5, 10));
            trainee.setAddress("Varash");
            traineeDao.save(trainee);

            Training training = new Training();
            training.setTrainee(trainee);
            training.setTrainer(trainer);
            training.setTrainingName("Evening Session");
            training.setTrainingType(type);
            training.setTrainingDate(LocalDate.now());
            training.setTrainingDuration(60);
            trainingDao.save(training);

            sessionFactory.getCurrentSession().flush();

            assertTrue(userDao.existsByUsername(trainerUsername));
            assertFalse(userDao.existsByUsername("NonExistent." + suffix));
            assertTrue(userDao.findByUsername(traineeUsername).isPresent());
            assertTrue(userDao.findByUsername("NonExistent." + suffix).isEmpty());

            assertEquals(1, trainingDao.findTraineeTrainingsByCriteria(
                    traineeUsername, null, null, null, null
            ).size());
            assertTrue(trainingDao.findTraineeTrainingsByCriteria(
                    traineeUsername, LocalDate.now().plusDays(1), LocalDate.now().plusDays(5), null, null
            ).isEmpty());

            assertEquals(1, trainingDao.findTrainerTrainingsByCriteria(
                    trainerUsername, null, null, null
            ).size());
            assertTrue(trainingDao.findTrainerTrainingsByCriteria(
                    trainerUsername, null, null, "WrongTraineeName"
            ).isEmpty());
        });
    }
}