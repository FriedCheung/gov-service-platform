# GovService Platform

A portfolio-grade **government service workflow management** demo built with Java 21 and Spring Boot. It models service catalogues, application cases, review decisions, and operational reporting.

> This is an independently developed learning/demo project. It is not an official product of Inspur, nor does it reproduce any proprietary government system.

## Goals

- Demonstrate Java, Spring Boot, REST API design, MyBatis, MySQL, Redis, validation, and automated tests.
- Model a realistic workflow: draft application → submit → accept/reject → complete.
- Keep business rules in the service layer and persistence in mapper/repository components.
- Provide reproducible local infrastructure with Docker Compose.

## Technology

| Layer | Technology |
|---|---|
| Runtime | Java 21 |
| Backend | Spring Boot 3.4, Spring MVC, Bean Validation |
| Persistence | MyBatis, MySQL 8.4 |
| Cache | Redis 7.4 (reserved for the next implementation milestone) |
| API docs | Springdoc OpenAPI |
| Tests | JUnit 5, Spring Boot Test |
| Infrastructure | Docker Compose, Maven |

## Repository layout

```text
backend/       Spring Boot REST API
database/      Schema and seed data
docs/          Architecture and API notes
scripts/       Local helper scripts
compose.yaml   MySQL and Redis
```

## Quick start

Requirements: JDK 21, Maven 3.9+, Docker Desktop with Compose.

1. Start infrastructure:

   ```bash
   docker compose up -d
   ```

2. Start the API:

   ```bash
   cd backend
   mvn spring-boot:run
   ```

3. Check health:

   ```bash
   curl http://localhost:8080/api/health
   ```

4. Open API documentation at http://localhost:8080/swagger-ui.html.

Default local database: `gov_service`, user `gov`, password `gov_dev_password`. Change these values before using any shared or production environment.

## Current milestone

The initial commit establishes the backend foundation, database schema, health endpoint, service-item and application-case APIs, and tests. Authentication, role-based access control, Redis caching, frontend UI, workflow audit trail, and CI are planned follow-up milestones.

## License

MIT. See [LICENSE](LICENSE).
