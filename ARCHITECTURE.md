# AURORA — Architecture & Domain Design Document

## 1. Domain-Driven & Clean Architecture

AURORA is structured as a modular monolith organized strictly into explicit domain packages:

```text
com.aurora.bank
├── identity            # User, Sessions, Auth, MFA, Passwords
├── organization        # Corporate Group, Legal Entities, Business Units
├── entitlement         # Roles, Permissions, Approval Limits
├── account             # Bank Accounts, Balance Histories
├── beneficiary         # Saved Counterparties, Lifecycle Workflow
├── payment             # Payment Hub, Limit Engine, Idempotency Safety
├── approval            # Maker-Checker Engine, Multi-Tier Policies, SoD
├── transaction         # Double-Entry Immutable Ledger Transactions
├── collection          # Collections, Virtual Accounts, Receivables
├── reconciliation      # Auto-Match Engine (Matched, Partial, Unmatched)
├── cashmanagement      # Aggregated Cash Position & 30-Day Forecast
├── liquidity           # Sweep Rules & Zero Balancing Simulation
├── fx                  # Live Rate Ticker & Spot/Forward Trades
├── lending             # Credit Lines, Working Capital Loans
├── tradefinance        # Letters of Credit (LC) & Bank Guarantees
├── investment          # Money Market & Term Deposits Portfolio
├── treasury            # CFO Command Cockpit
├── notification        # Brevo Email & In-App Alert Dispatcher
├── reporting           # Financial Reports Engine & CSV/Excel Exports
├── analytics           # BI Metrics & Cash Trend Visualizations
├── integration         # ERP Connectors (SAP/Oracle/Dynamics) & Webhooks
├── audit               # Security & Transaction Audit Trail
├── ai                  # Aurora Financial Intelligence Provider
├── administration      # Configuration Menu Engine & Feature Flags
└── shared              # MoneyUtils, ApiResponse, GlobalExceptionHandler
```

## 2. Event Architecture & Kafka Fallback Mode

AURORA utilizes an event-driven domain publisher pattern (`EventPublisher.java`). 

When Kafka is enabled (`aurora.kafka.enabled=true`), events are streamed to Apache Kafka topics (`payment-events`, `audit-events`). When running in lightweight local demo or standalone mode (`aurora.kafka.enabled=false`), the system gracefully falls back to Spring ApplicationEventPublisher in-process event listeners without requiring an external Kafka cluster.

When key domain transactions complete, domain events are dispatched and signed with HMAC-SHA256 headers (`X-Aurora-Signature`):

```mermaid
graph LR
    PaymentCompletedEvent --> EventPublisher
    EventPublisher --> WebhookEngine
    WebhookEngine --> ComputeHMAC[Compute SHA256 Signature]
    ComputeHMAC --> OutboundHTTP[POST Target Webhook URL]
```
