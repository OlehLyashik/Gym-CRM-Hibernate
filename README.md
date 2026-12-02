
Persistence layer for the **Gym CRM System** built with **Spring Framework**, **Hibernate ORM 6.6**, **MySQL**, and **HikariCP**, verified with **JUnit 5 + Mockito** and database tests.
## Requirements
- **JDK 21** (pinned via `maven.compiler.release=21`)
- **MySQL 8.x** running locally
## Configuration
Set database connection details in `src/main/resources/application.properties` or via environment variables:
- `DB_USERNAME` (default: `root`)
- `DB_PASSWORD`
Reference `training_types` (`Fitness`, `Yoga`, `Zumba`, `Stretching`, `Resistance`) are automatically seeded on startup via `TrainingTypeDataInitializer` (and `init-training-types.sql` is also available in `src/main/resources/`).
## Build & Tests
Run unit tests:
mvn clean test
```

Run all tests (including DB integration tests) and verify the **JaCoCo** coverage gate (`>= 80%`):
```bash
mvn clean verify -Drun.db.tests=true
```