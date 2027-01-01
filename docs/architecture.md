# Architecture

GovService is an independently developed portfolio demo, designed as a modular monolith.

## Modules
- serviceitem: enabled service catalogue queries.
- casework: application creation, submission, review, and event recording.
- common: API response and centralized exception handling.
- health: liveness endpoint.

## Application lifecycle

```text
DRAFT --submit--> SUBMITTED --approve--> APPROVED
                              \--reject--> REJECTED
```

Only DRAFT cases can be submitted, and only SUBMITTED cases can be reviewed. Review updates the case and writes a corresponding case_event in the same transaction.

## Integrity and validation
- Foreign key from application_case to service_item.
- Unique case number.
- Conditional state updates prevent invalid repeated transitions.
- HTTP request validation for applicant and reviewer fields.
- Review decisions and their audit event are committed transactionally.
- Database credentials can be overridden with environment variables.

## Known demo limitation
Reviewer identity is currently supplied by the request. This is only a demonstration field; it must be replaced by the authenticated principal after Spring Security and role-based access control are added.

## Planned milestones
1. Add reviewer authentication and RBAC permissions.
2. Add Redis caching for service catalogue.
3. Add pagination and query filters.
4. Add Vue 3 + TypeScript administration UI.
5. Add integration tests and GitHub Actions CI.
