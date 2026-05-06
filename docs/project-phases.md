# Phase 2 to Phase 4 Project Coverage

## Phase 2: Prototype

### Prototype Summary

The proposed software is a healthcare management platform that supports two main user groups: patients and doctors. The prototype already demonstrates the core workflows needed to validate the idea before full production development:

- Patient registration and login
- Doctor registration and login
- Patient dashboard for viewing appointments and medical records
- Doctor dashboard for reviewing patients and managing schedules
- Appointment booking and appointment status tracking
- Doctor availability management
- Profile management for both user types

This prototype is intentionally incomplete compared with a production-ready system, but it is sufficient to validate:

- the data model,
- user roles and permissions,
- the scheduling workflow,
- the medical record workflow,
- and the frontend-to-backend integration.

### Programming Best Practices Used

The implementation follows common Google-style best practices for the chosen languages:

- Java backend:
  - Use descriptive class and method names.
  - Keep controllers thin and move business logic into services.
  - Use DTOs for request and response payloads instead of exposing entities directly.
  - Use constructor injection for dependencies.
  - Use enums for fixed states such as `Role` and `AppointmentStatus`.
  - Keep database access inside repository interfaces.
  - Use transaction boundaries for seed and data mutation workflows.

- JavaScript/React frontend:
  - Use small, focused components.
  - Separate API access into a dedicated axios client.
  - Keep route definitions centralized in `App.jsx`.
  - Use hooks for local component state and side effects.
  - Keep reusable primitives in component files instead of repeating markup.

These practices match the structure already present in the codebase and reduce coupling, which makes the prototype easier to test and extend.

## Design Pattern

### Pattern Chosen: Repository Pattern

The software clearly uses the Repository Pattern on the backend.

How it appears in the application:

- `UserRepo`
- `DoctorRepo`
- `PatientRepo`
- `AppointmentRepo`
- `AvailabilityRepo`
- `MedicalRecordRepo`
- `NotificationRepo`

These repository interfaces isolate persistence logic from the rest of the application. The service layer injects them and performs business rules, while controllers call services instead of querying the database directly.

### How the Pattern Was Applied

- Controllers handle HTTP requests only.
- Services handle business rules and validation flow.
- Repositories handle database access.
- Entities represent persisted state.
- DTOs separate external API contracts from internal entities.

This is visible in files such as:

- `backend/src/main/java/com/auca/backend/controller/AuthController.java`
- `backend/src/main/java/com/auca/backend/service/AuthService.java`
- `backend/src/main/java/com/auca/backend/repository/UserRepo.java`

## Phase 3: Dockerization

### Dockerization Process

Dockerizing an application usually follows these steps:

1. Identify runtime requirements for each part of the system.
2. Create a Dockerfile for each service.
3. Separate build-time dependencies from runtime dependencies using multi-stage builds.
4. Expose only the required ports.
5. Use environment variables for configuration.
6. Connect services with Docker Compose.
7. Add a database container if the app depends on persistent storage.
8. Test the containerized system locally before deployment.

### Docker Implementation in This Project

The project is set up for containerized development with:

- a backend image for Spring Boot,
- a frontend image for the React build,
- a PostgreSQL service for data persistence,
- and a Docker Compose file to run everything together.

The backend is configured to read database settings from environment variables, so it can connect either to a local database or the Docker database service.

### Notes on Seed Data

The compose setup enables the `seed` profile so the demo environment loads sample users, doctors, appointments, medical records, and notifications automatically.

## Version Control System

### SVN Setup Notes

If SVN is used for this project, the repository should be organized with a standard layout:

- `trunk/` for active development
- `branches/` for experimental or release branches
- `tags/` for version snapshots

Only necessary application files should be tracked:

- backend source code
- frontend source code
- Docker files
- documentation
- configuration files

Generated folders should not be committed:

- `node_modules/`
- `backend/target/`
- temporary logs
- build caches

### Typical SVN Workflow

```bash
svn checkout <repo-url> project
svn add backend frontend docs Dockerfile docker-compose.yml
svn commit -m "Initial project capture"
```

In a lab or report setting, the important point is that the version control system captures the complete application source, configuration, and documentation required to rebuild the project.

## Phase 4: Test Plan

### Test Strategy

The application should be tested at three levels:

- unit testing for isolated business logic,
- integration testing for backend API and database workflows,
- frontend workflow testing for user journeys.

### Key Test Areas

- Authentication
  - valid patient login
  - valid doctor login
  - invalid credentials rejected

- Registration
  - patient registration
  - doctor registration
  - duplicate email rejection

- Appointments
  - create appointment
  - prevent invalid slot selection
  - verify status transitions

- Availability
  - add availability slot
  - mark slot unavailable after booking

- Medical Records
  - create a record for a completed appointment
  - view patient records

- Profiles
  - update patient profile
  - update doctor profile

### Expected Test Evidence

- backend unit and integration tests passing,
- frontend lint/build passing,
- seeded demo data visible in the application,
- and core user journeys working end to end.

## Prototype Files That Support the Report

- `backend/src/main/java/com/auca/backend/config/DataSeeder.java`
- `backend/src/main/java/com/auca/backend/controller/AuthController.java`
- `backend/src/main/java/com/auca/backend/service/AuthService.java`
- `frontend/src/App.jsx`
- `frontend/src/api/axios.js`
