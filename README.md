# GovService Platform

A portfolio-grade **government service workflow management** demo built with Java 21 and Spring Boot. It models service catalogues, application cases, review decisions, and operational reporting.

> This is an independently developed learning/demo project. It is not an official product of Inspur, nor does it reproduce any proprietary government system.

## Goals
- Demonstrate Java, Spring Boot, REST API design, MyBatis, MySQL, validation, transactions, and automated tests.
- Model a workflow: draft → submit → approve/reject.
- Keep business rules in the service layer and persistence in mapper components.
- Provide reproducible local infrastructure with Docker Compose.

## Technology

| Layer | Technology |
|---|---|
| Runtime | Java 21 |
| Backend | Spring Boot 3.4, Spring MVC, Bean Validation |
| Persistence | MyBatis, MySQL 8.4 |
| Cache | Redis 7.4 (next milestone) |
| API docs | Springdoc OpenAPI |
| Tests | JUnit 5, Spring Boot Test |
| Infrastructure | Docker Compose, Maven |

## Quick start
Requirements: JDK 21, Maven 3.9+, Docker Desktop with Compose.

1. Start infrastructure: `docker compose up -d`
2. Start API: `cd backend` then `mvn spring-boot:run`
3. Check health: `curl http://localhost:8080/api/health`
4. Open API docs: http://localhost:8080/swagger-ui.html

The Compose file binds MySQL to 127.0.0.1:3307 and Redis to 127.0.0.1:6380. Local demo credentials are defined in compose.yaml; change them before any shared deployment.

## Current milestone
The first milestone includes service catalogue queries and case creation/submission. The second milestone adds approve/reject decisions and a transactional case-event audit record. Authentication, role-based access control, Redis caching, frontend UI, and CI remain future milestones.

## Repository layout
- `backend/`: Spring Boot API
- `database/`: schema, seed data, and migration scripts
- `docs/`: architecture and API notes
- `compose.yaml`: local MySQL and Redis

## License
MIT. See [LICENSE](LICENSE).
