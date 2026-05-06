# Software Test Plan

## Objective

Validate that the healthcare management prototype works correctly for patient and doctor workflows, authentication, appointment scheduling, availability management, and medical records.

## Scope

The plan covers:

- backend API behavior,
- frontend route and UI behavior,
- database-backed flows,
- and seeded demo data.

## Test Types

### Unit Tests

Focus on isolated logic in services and utility classes.

### Integration Tests

Focus on controller-to-service-to-database flows.

### End-to-End Tests

Focus on complete user journeys in the frontend.

## Test Cases

| ID | Area | Test | Expected Result |
| --- | --- | --- | --- |
| T01 | Auth | Login with valid patient credentials | User receives token and patient role |
| T02 | Auth | Login with valid doctor credentials | User receives token and doctor role |
| T03 | Auth | Login with invalid password | Access denied |
| T04 | Registration | Register new patient | Account created successfully |
| T05 | Registration | Register new doctor | Account created successfully |
| T06 | Appointments | Book appointment using an available slot | Appointment created |
| T07 | Appointments | Book unavailable slot | Request rejected |
| T08 | Availability | Create doctor availability | Slot saved |
| T09 | Availability | Mark booked slot unavailable | Slot status updates |
| T10 | Medical Records | Create a record for an appointment | Record saved and linked |
| T11 | Medical Records | View patient records | Records displayed correctly |
| T12 | Profiles | Update patient profile | Changes saved |
| T13 | Profiles | Update doctor profile | Changes saved |
| T14 | Routing | Open patient dashboard | Patient layout renders |
| T15 | Routing | Open doctor dashboard | Doctor layout renders |

## Entry Criteria

- Backend builds successfully.
- Database is running.
- Seed data is available for testing.

## Exit Criteria

- Critical test cases pass.
- No blocking authentication or appointment bugs remain.
- Seeded demo flows work end to end.

## Tools

- Backend: Maven, Spring Boot test support
- Frontend: ESLint, Vite build
- Database: PostgreSQL
- Browser testing: manual verification in Chrome or Edge
