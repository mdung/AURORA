# AURORA — Security Baseline & Compliance Specification

## 1. Banking Security Principles
AURORA adheres strictly to enterprise banking security baselines:

* **Authentication:** Password hashing via BCrypt / Argon2id. Short-lived JWT access tokens and Refresh Token Rotation.
* **Segregation of Duties (SoD):** Enforced at backend service level. Payment makers are strictly prohibited from approving their own financial transactions.
* **Audit Trail:** Every login, payment creation, approval, and administrative edit generates an immutable `AuditEvent` log record with timestamp, IP address, correlation ID, and user identity.
* **Financial Integrity:** All monetary calculations use `java.math.BigDecimal` with `HALF_EVEN` rounding. Floating-point arithmetic is strictly prohibited.
* **Idempotency:** Payment endpoints check `Idempotency-Key` headers to prevent accidental duplicate submission.
