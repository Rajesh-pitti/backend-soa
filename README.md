# HealthConnect Backend

Java 17 microservices using Spring Boot 3.4.5 and Spring Cloud 2024.0.2:

| Project | Service name | Port |
|---|---|---:|
| eureka-server | EUREKA-SERVER | 8761 |
| apigateway | API-GATEWAY | 8080 |
| authservice | AUTH-SERVICE | 8085 |
| paitentservice | PATIENT-SERVICE | 8081 |
| practitionerservice | PRACTITIONER-SERVICE | 8082 |
| appointmentservice | APPOINTMENT-SERVICE | 8083 |

Domain services use PostgreSQL. Create the databases `healthconnect_auth`, `healthconnect_patient`, `healthconnect_practitioner`, and `healthconnect_appointment` in PostgreSQL, then configure `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables as needed. By default, services connect to `jdbc:postgresql://localhost:5432/<database>?currentSchema=public` using the `postgres` user and password.

Register and login through `POST /api/auth/register` and `POST /api/auth/login`; send the returned JWT as `Authorization: Bearer <token>`. The gateway exposes Eureka load-balanced routes for `/api/auth/**`, `/api/patients/**`, `/api/practitioners/**`, and `/api/appointments/**`, validates the shared `JWT_SECRET`, and allows development CORS.

Appointment statuses: `PENDING`, `CONFIRMED`, `CANCELLED`, `COMPLETED`. Consultation statuses: `NOT_STARTED`, `IN_PROGRESS`, `COMPLETED`. Practitioner/time conflicts return HTTP 409.

Start Eureka first, then run each service with `mvnw.cmd spring-boot:run`.
# backend-soa
