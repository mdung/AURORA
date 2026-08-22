# AURORA — End-to-End Demonstration Guide

## Scenario A: Payment Submission & Maker-Checker Segregation of Duties (SoD)

1. **Log in as Accountant (Maker):**
   * Go to `http://localhost:5173/login`
   * Select **Accountant (Maker)** quick chip (`accountant@aurora-demo.com` / `Demo@123456`)
   * Go to **Payments** -> Click **8-Step Payment Wizard**
   * Submit a payment of **3,000,000,000 VND** to *Siemens Industrial AG*.
   * Verify system sets status to `PENDING_APPROVAL` and dispatches Brevo transactional email notification.

2. **Test Segregation of Duties (SoD) Block:**
   * Go to **Approval Inbox** (`/approvals`).
   * Attempt to approve the transaction as `accountant@aurora-demo.com`.
   * **Result:** System blocks self-approval: `Segregation of Duties Violation: Maker cannot approve their own transaction.`

3. **Log in as Approver (Checker):**
   * Log out and sign in as **Approver (Checker)** (`approver@aurora-demo.com` / `Demo@123456`).
   * Navigate to **Approval Inbox** -> Click **Approve**.
   * **Result:** Transaction completes; double-entry ledger debit/credit is written; available account balance updates; Brevo notification email is sent to maker; audit trail records approval decision.

---

## Scenario B: FX Hedging & International Trade

1. Log in as **Treasurer** (`treasurer@aurora-demo.com`).
2. Navigate to **FX & Exposure Workspace** (`/fx`).
3. View simulated live rates ticker (USD/VND @ 25,450).
4. Enter Buy Amount **500,000 USD** -> Click **Confirm & Book FX Trade**.
5. Verify spot deal `FX-2026-xxx` is booked and hedged ratio updates.
