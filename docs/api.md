# REST API

Base URL: `http://localhost:8080`

- `GET /api/health`
- `GET /api/service-items`
- `GET /api/service-items/{id}`
- `POST /api/cases`
- `GET /api/cases` (latest 100)
- `POST /api/cases/{id}/submit`

Create case body:

```json
{
  "serviceItemId": 1,
  "applicantName": "Zhang San",
  "applicantPhone": "13800000000",
  "applicationNote": "Example application"
}
```

Success responses contain `success`, `data`, and `message`. Invalid input and missing records return HTTP 400; invalid workflow transitions return HTTP 409.
