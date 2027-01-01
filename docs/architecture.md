# Architecture

GovService is an independently developed portfolio demo, designed as a modular monolith.

## Modules
- serviceitem: enabled service catalogue queries.
- casework: application creation, listing, and submission.
- common: API response and centralized exception handling.
- health: liveness endpoint.

## Initial workflow
`DRAFT --submit--> SUBMITTED`

Only DRAFT cases can be submitted. Review, rejection, completion, operator identity, and immutable audit events are future milestones.

## Integrity and validation
- Foreign key from application_case to service_item.
- Unique case number.
- Conditional state update prevents repeated submission.
- HTTP request validation for applicant fields.
- Database credentials can be overridden with environment variables.

## Planned milestones
1. Review decisions and case-event audit log.
2. Spring Security, JWT, and role-based access.
3. Redis caching for service catalogue.
4. Pagination and query filters.
5. Vue 3 + TypeScript admin frontend.
6. Integration tests and GitHub Actions CI.
