# Authentication and authorization

## Authentication
- Register: `POST /api/auth/register`. Public registration always creates the `APPLICANT` role.
- Login: `POST /api/auth/login`. Returns a signed JWT access token.
- Send the token with protected requests: `Authorization: Bearer <accessToken>`.
- Passwords are stored using BCrypt; plaintext passwords are never persisted.

## Roles
- `APPLICANT`: may access case endpoints and service catalogue endpoints.
- `REVIEWER`: may access case endpoints, including review.
- `ADMIN`: may access case endpoints, including review.

## Provisioning reviewer/admin accounts
Public registration cannot assign privileged roles. In this demo, an operator must provision a trusted account through a controlled administrative process. Do not promote accounts by accepting a role from a public request. For local experiments, generate a BCrypt hash in a trusted environment and insert the account with role `REVIEWER` or `ADMIN`.

## Security limitations
This is a portfolio demo, not a production identity platform. It does not yet implement refresh tokens, token revocation, account lockout, email/phone verification, ownership-scoped case queries, or a complete administrative user-management interface. Configure a unique secret through `JWT_SECRET`; never commit a production secret.
