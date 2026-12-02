# Gym CRM System — Hibernate Persistence Layer

Persistence layer implementation for the **Gym CRM System** built with **Spring Framework**, **Hibernate ORM 6.6**, **MySQL**, and **HikariCP**, verified with **JUnit 5**, **Mockito**, and database integration tests.

## Requirements

- **JDK 21** (pinned via `maven.compiler.release=21` in `pom.xml`)
- **MySQL 8.x** running locally
- **Maven 3.9+** (or bundled Maven in IntelliJ IDEA)

## Architecture Overview

- **Entities (`com.epam.gym.entity`):** `User`, `Trainee`, `Trainer`, `Training`, `TrainingType`.
- **DAOs (`com.epam.gym.dao`):** `UserDao`, `TraineeDao`, `TrainerDao`, `TrainingDao`, `TrainingTypeDao` and their Hibernate `SessionFactory`-based implementations.
- **Services (`com.epam.gym.service`):** `AuthService`, `TraineeService`, `TrainerService`, `TrainingService`.
- **Facade (`com.epam.gym.facade`):** `GymFacade` providing a unified entry point for profile, authentication, and training workflows.

## Configuration & Database Initialization

Database connection properties are configured in `src/main/resources/application.properties` and support environment variable overrides so credentials are not hardcoded:

- `DB_USERNAME` (default: `root`)
- `DB_PASSWORD` (required when running against local MySQL)

Reference `training_types` (`Fitness`, `Yoga`, `Zumba`, `Stretching`, `Resistance`) are seeded automatically at application startup via `TrainingTypeDataInitializer` (`@PostConstruct`). A standalone SQL script (`src/main/resources/init-training-types.sql`) is also included for manual inspection or initialization.

## Build & Tests

Run unit tests (database integration tests are skipped by default):

```bash
mvn clean test
```

Run the full test suite (including MySQL integration tests) and verify the **JaCoCo** coverage gate (`>= 80%`):

```bash
mvn clean verify -Drun.db.tests=true
```

*(Make sure `DB_PASSWORD` is set in your environment before running with `-Drun.db.tests=true`.)*

## Recent Improvements (Mentor Review Updates)

- **Startup Reference Data Seeding:** Added `TrainingTypeDataInitializer` (`@PostConstruct`) alongside `init-training-types.sql` so `training_types` are populated automatically on a fresh database, and switched trainer creation to look up specialization by name rather than brittle numeric IDs.
- **Test Coverage & JaCoCo Gate (`>= 80%`):** Added DAO, configuration, initializer, entity, `Main`, and real MySQL integration tests (`DaoIntegrationTest`, `TrainingAndUserDaoIntegrationTest`, `HibernateConfigTest`, `TrainingTypeDataInitializerTest`, `EntityModelTest`, `MainTest`) enforced by JaCoCo during `mvn verify`.
- **Externalized Credentials & Repository Hygiene:** Switched DB credentials to environment variables (`DB_USERNAME`, `DB_PASSWORD`), added `.gitignore`, and removed `target/` build artifacts from version control.
- **Security & Access Control:** Implemented password hashing, added caller-only profile access checks without returning passwords in profile lookups, restricted `addTraining` to participants of the training, enforced `isActive` user checks on authentication/actions, and prevented `updateProfile` from modifying `isActive` directly.
- **Logging & Build Configuration:** Replaced plain-text password console output in `Main` with structured SLF4J logging without exposing passwords, disabled duplicate SQL logging (`show_sql=false`), and pinned JDK 21 in `pom.xml`.
- **Spring + Hibernate 6 Integration Note:** Spring Framework 6 (`spring-orm`) provides Hibernate 6 support under the `org.springframework.orm.hibernate5` package (`LocalSessionFactoryBean` and `HibernateTransactionManager`), which is the intended Spring 6 integration layer for Hibernate 6.6.
