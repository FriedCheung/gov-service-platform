# GovService Platform

A portfolio-grade **government service workflow management** demo built with Java 21 and Spring Boot. It models service catalogues, application cases, review decisions, and operational reporting.

> This is an independently developed learning/demo project. It is not an official product of Inspur, nor does it reproduce any proprietary government system.

## Goals
- Demonstrate Java, Spring Boot, REST API design, Spring Security, JWT, RBAC, MyBatis, MySQL, validation, transactions, and automated tests.
- Model a workflow: draft → submit → approve/reject.
- Keep business rules in the service layer and persistence in mapper components.
- Provide reproducible local infrastructure with Docker Compose.

## Technology

| Layer | Technology |
|---|---|
| Runtime | Java 21 |
| Backend | Spring Boot 3.4, Spring MVC, Spring Security |
| Authentication | JWT, BCrypt, role-based access control |
| Persistence | MyBatis, MySQL 8.4 |
| Cache | Redis 7.4 (planned) |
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

## Authentication quick test

Register an applicant:

```bash
curl -X POST http://localhost:8080/api/auth/register -H "Content-Type: application/json" -d "{\"username\":\"demo_user\",\"password\":\"DemoPass123\",\"displayName\":\"Demo Applicant\"}"
```

Login at `POST /api/auth/login` with username and password. Copy `accessToken` from the response and send it on protected requests as `Authorization: Bearer <accessToken>`.

Public registration always creates the `APPLICANT` role. Reviewer/admin roles must be provisioned through a trusted administrative process; a public registration request cannot assign privileged roles.

## Current milestone
The project includes service catalogue queries, case creation/submission, approve/reject decisions, transactional case-event auditing, JWT login/registration, BCrypt password hashing, and basic role authorization. See [docs/security.md](docs/security.md) for the security model and known limitations.

## Repository layout
- `backend/`: Spring Boot API
- `database/`: schema, seed data, and migration scripts
- `docs/`: architecture, API, and security notes
- `compose.yaml`: local MySQL and Redis

## License
MIT. See [LICENSE](LICENSE).
