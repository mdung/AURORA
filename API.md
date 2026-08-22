# AURORA — OpenAPI & REST Catalog Specification

## OpenAPI 3.0 Documentation
Interactive Swagger UI is exposed at: `http://localhost:8080/swagger-ui.html`

## Endpoint Catalog Overview

### Authentication & Identity (`/api/v1/auth`)
* `POST /api/v1/auth/login` — Sign in & receive JWT access + refresh tokens
* `POST /api/v1/auth/forgot-password` — Generate password reset token & send email
* `POST /api/v1/auth/reset-password` — Complete password reset
* `GET /api/v1/auth/me` — Get authenticated user details & permissions
* `PUT /api/v1/auth/preferences` — Save user language (EN/VI) and theme

### Payment Hub & Approvals (`/api/v1/payments`, `/api/v1/approvals`)
* `GET /api/v1/payments` — List payments for organization
* `POST /api/v1/payments` — Submit payment (Triggers approval workflow if > 100M VND)
* `GET /api/v1/approvals` — Inbox of pending approvals requiring decision
* `POST /api/v1/approvals/{id}/approve` — Approve request & execute double-entry ledger debit/credit
* `POST /api/v1/approvals/{id}/reject` — Reject request with comments

### Treasury, Cash & FX (`/api/v1/cash-management`, `/api/v1/fx`, `/api/v1/treasury`)
* `GET /api/v1/cash-management/position` — Real-time cash breakdown by currency and legal entity
* `GET /api/v1/cash-management/forecast` — 30-day cash flow forecast
* `GET /api/v1/fx/rates` — Simulated currency rate ticker
* `POST /api/v1/fx/deals` — Book spot or forward FX trade
* `GET /api/v1/treasury/cockpit` — CFO executive cockpit summary
