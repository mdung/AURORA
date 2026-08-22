# AURORA — Corporate Banking & Treasury Operating System

> **Tagline:** One intelligent financial operating system for modern enterprises.

AURORA is a production-oriented Corporate Digital Banking & Treasury Operating System built with Java 21, Spring Boot 3.3.5, React 19, TypeScript, Tailwind CSS, Flyway, H2 / PostgreSQL, Brevo Email Integration, and AI Financial Intelligence.

---

## 1. System Architecture

```mermaid
graph TD
    Client[React 19 + TypeScript Frontend] -->|REST / JWT| Gateway[Spring Security 6 BFF]
    Gateway --> IdentityService[Identity & Entitlements]
    Gateway --> OrgService[Organization & Legal Entities]
    Gateway --> AccountService[Accounts & Portfolio]
    Gateway --> PaymentService[Payment Hub & Limit Engine]
    Gateway --> ApprovalService[Maker-Checker Approval Engine]
    Gateway --> LedgerService[Immutable Double-Entry Ledger]
    Gateway --> FxService[FX Rates & Risk Exposures]
    Gateway --> AIService[Aurora Assistant AI Provider]
    Gateway --> NotificationService[Brevo Email & In-App Alerts]
    
    LedgerService --> Database[(PostgreSQL / H2 Database)]
```

---

## 2. Payment Lifecycle & Approval Workflow

```mermaid
sequenceDiagram
    autonumber
    actor Maker as Accountant (Maker)
    participant PaymentHub as Payment Hub
    participant LimitEngine as Limit & Approval Engine
    actor Approver as Finance Director (Approver)
    participant Ledger as Double-Entry Ledger
    participant Notification as Brevo & Notification Center

    Maker->>PaymentHub: Submit Payment (> 100M VND)
    PaymentHub->>LimitEngine: Evaluate Approval Policy
    LimitEngine-->>PaymentHub: Requires Approval (Status: PENDING_APPROVAL)
    PaymentHub font-semibold->>Approver: Dispatch Approval Request to Inbox
    
    note over Approver,LimitEngine: Segregation of Duties (SoD) Enforced:<br/>Maker cannot self-approve transaction.
    
    Approver->>LimitEngine: Approve Request with Comments
    LimitEngine->>Ledger: Debit Source Account, Credit Beneficiary
    Ledger font-semibold->>PaymentHub: Set Payment Status to COMPLETED
    PaymentHub->>Notification: Dispatch Brevo Transactional Email & Audit Record
```

---

## 3. Seed Demo Credentials (Password: `Demo@123456`)

| Role | Username / Email | Job Title | Capabilities |
| :--- | :--- | :--- | :--- |
| **Group CFO** | `cfo@aurora-demo.com` | Group Chief Financial Officer | Full Executive View & High Approval Authority |
| **Group Treasurer** | `treasurer@aurora-demo.com` | Head of Global Treasury | FX Trading, Liquidity Sweeps & Investments |
| **Accountant** | `accountant@aurora-demo.com` | Senior Treasury Accountant | Payment Creation (Maker) & Reconciliation |
| **Approver** | `approver@aurora-demo.com` | VP of Corporate Finance | Approval Inbox Checker & SoD Decision Maker |
| **Corporate Admin** | `admin@aurora-demo.com` | System Administrator | User Management, Feature Flags & Menu Engine |

---

## 4. Getting Started Locally

### Prerequisites
* Java 21+
* Maven 3.9+
* Node.js v24+
* Docker (Optional for PostgreSQL profile)

### Quick Start (Standalone Execution)

#### 1. Launch Spring Boot Backend:
```bash
cd backend
mvn spring-boot:run
```
*Backend runs on `http://localhost:8080` with H2 in-memory DB and pre-populated seed data.*

#### 2. Launch React 19 Frontend:
```bash
cd frontend
npm install
npm run dev
```
*Frontend runs on `http://localhost:5173`.*

---

## 5. Docker Deployment

```bash
docker compose up -d
```
Runs PostgreSQL 16, Spring Boot Backend, and Vite Production Bundle in isolated containers.
