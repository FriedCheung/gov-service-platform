# REST API

Base URL: `http://localhost:8080`

## Health
- `GET /api/health`

## Service catalogue
- `GET /api/service-items`
- `GET /api/service-items/{id}`

## Application cases
- `POST /api/cases`
- `GET /api/cases` (latest 100)
- `POST /api/cases/{id}/submit`
- `POST /api/cases/{id}/review`

Create case body:

```json
{
  "serviceItemId": 1,
  "applicantName": "Zhang San",
  "applicantPhone": "13800000000",
  "applicationNote": "Example application"
}
```

Review body:

```json
{
  "decision": "APPROVE",
  "reviewerName": "Demo Reviewer",
  "comment": "Materials checked in this demonstration."
}
```

Allowed decisions are `APPROVE` and `REJECT`. A review is accepted only when the case is in `SUBMITTED` state. The operation and its audit event are committed in one database transaction.

Success responses contain `success`, `data`, and `message`. Invalid input and missing records return HTTP 400; invalid workflow transitions return HTTP 409.

> Demo limitation: reviewerName is supplied by the request because authentication is not implemented yet. It is not a trustworthy identity or access-control mechanism. The next security milestone will derive the actor from the authenticated principal.
