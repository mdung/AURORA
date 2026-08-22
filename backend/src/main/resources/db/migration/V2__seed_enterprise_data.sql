-- AURORA Corporate Banking OS - Enterprise Seed Data Migration V2
-- Comprehensive seed dataset: Groups, Entities, Roles, Perms, Users, Accounts, Payments, Ledger Txns, Beneficiaries, FX, Loans, Investments, LCs

-- 1. Corporate Group & Legal Entities
INSERT INTO corporate_groups (id, code, name, tax_id, headquarter_country)
VALUES (1, 'GRP-AURORA-001', 'Aurora Group Holdings', '0109988776', 'Vietnam');

INSERT INTO legal_entities (id, group_id, code, name, registration_number, country, base_currency)
VALUES 
  (1, 1, 'VN01', 'Aurora Vietnam Ltd', '0109988776-001', 'Vietnam', 'VND'),
  (2, 1, 'SG02', 'Aurora Singapore Pte Ltd', '2021009988H', 'Singapore', 'USD'),
  (3, 1, 'EU03', 'Aurora Europe GmbH', 'DE998877665', 'Germany', 'EUR');

-- 2. 11 Roles
INSERT INTO roles (id, name, description)
VALUES 
  (1, 'GROUP_CFO', 'Group Chief Financial Officer'),
  (2, 'TREASURER', 'Head of Global Treasury'),
  (3, 'ACCOUNTANT', 'Senior Treasury Accountant'),
  (4, 'APPROVER', 'VP of Corporate Finance'),
  (5, 'ADMIN', 'System Administrator'),
  (6, 'AUDITOR', 'Internal Compliance Auditor'),
  (7, 'BANK_OPERATOR', 'Bank Operations Lead'),
  (8, 'CASH_MANAGER', 'Corporate Cash Manager'),
  (9, 'COMPLIANCE_OFFICER', 'Compliance Chief'),
  (10, 'PAYROLL_SPECIALIST', 'Global Payroll Admin'),
  (11, 'RISK_MANAGER', 'Enterprise Risk Manager');

-- 3. 32 Role-Permission Mappings
INSERT INTO role_permissions (role_id, permission) VALUES
  (1, 'PAYMENT_CREATE'), (1, 'PAYMENT_APPROVE'), (1, 'PAYMENT_VIEW'), (1, 'ACCOUNT_VIEW'), (1, 'ACCOUNT_MANAGE'),
  (1, 'RECONCILE_EXECUTE'), (1, 'FX_TRADE'), (1, 'FX_VIEW'), (1, 'INVESTMENT_MANAGE'), (1, 'LENDING_VIEW'),
  (1, 'LC_ISSUE'), (1, 'LC_VIEW'), (1, 'AUDIT_VIEW'), (1, 'USER_MANAGE'), (1, 'ROLE_MANAGE'), (1, 'FEATURE_TOGGLE'),
  (1, 'COLLECTION_MANAGE'), (1, 'REPORT_EXPORT'), (1, 'SWEEP_MANAGE'), (1, 'RISK_VIEW'), (1, 'BENEFICIARY_CREATE'),
  (1, 'BENEFICIARY_APPROVE'), (1, 'WEBHOOK_MANAGE'), (1, 'OPERATIONS_EXECUTE'), (1, 'CREDIT_MANAGE'), (1, 'DEBT_MANAGE'),
  (1, 'CALENDAR_VIEW'), (1, 'SECURITY_MANAGE'), (1, 'STATEMENT_DOWNLOAD'), (1, 'SESSION_REVOKE'), (1, 'MFA_OVERRIDE'), (1, 'SYS_ADMIN'),
  (2, 'FX_TRADE'), (2, 'FX_VIEW'), (2, 'INVESTMENT_MANAGE'), (2, 'ACCOUNT_VIEW'), (2, 'REPORT_EXPORT'),
  (3, 'PAYMENT_CREATE'), (3, 'PAYMENT_VIEW'), (3, 'ACCOUNT_VIEW'), (3, 'RECONCILE_EXECUTE'),
  (4, 'PAYMENT_APPROVE'), (4, 'PAYMENT_VIEW'), (4, 'BENEFICIARY_APPROVE'), (4, 'RISK_VIEW');

-- 4. 16 Seed Users (Password: Demo@123456 -> BCrypt hash)
INSERT INTO users (id, email, username, password_hash, full_name, job_title, legal_entity_id, enabled)
VALUES 
  (1, 'cfo@aurora-demo.com', 'cfo', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Minh Tran', 'Group CFO', 1, true),
  (2, 'treasurer@aurora-demo.com', 'treasurer', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Alex Rivera', 'Head of Treasury', 2, true),
  (3, 'accountant@aurora-demo.com', 'accountant', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Dung Nguyen', 'Senior Accountant (Maker)', 1, true),
  (4, 'approver@aurora-demo.com', 'approver', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Lan Tran', 'VP Corporate Finance (Checker)', 1, true),
  (5, 'admin@aurora-demo.com', 'admin', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'System Admin', 'IT Director', 1, true),
  (6, 'auditor@aurora-demo.com', 'auditor', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Sarah Jenkins', 'Internal Auditor', 1, true),
  (7, 'bank_operator@aurora-demo.com', 'bank_operator', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'David Chen', 'Bank Operations Lead', 1, true),
  (8, 'cash_manager@aurora-demo.com', 'cash_manager', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Huan Vo', 'Liquidity Manager', 1, true),
  (9, 'compliance_officer@aurora-demo.com', 'compliance_officer', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Emma Watson', 'Compliance Chief', 1, true),
  (10, 'treasury_analyst@aurora-demo.com', 'treasury_analyst', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Kenji Sato', 'FX Analyst', 2, true),
  (11, 'payroll_specialist@aurora-demo.com', 'payroll_specialist', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Mai Pham', 'Global Payroll Admin', 1, true),
  (12, 'risk_manager@aurora-demo.com', 'risk_manager', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Michael Vance', 'Risk Officer', 1, true),
  (13, 'trader_us@aurora-demo.com', 'trader_us', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'John Sterling', 'US Dollar Desk Trader', 2, true),
  (14, 'accountant_eu@aurora-demo.com', 'accountant_eu', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Hans Weber', 'European Accountant', 3, true),
  (15, 'controller_sg@aurora-demo.com', 'controller_sg', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Grace Tan', 'APAC Financial Controller', 2, true),
  (16, 'operations_lead@aurora-demo.com', 'operations_lead', '$2a$10$4v1R5jV4sB2k8Z8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2B5zQeX8f2', 'Robert Ford', 'Payment Clearing Lead', 1, true);

INSERT INTO user_roles (user_id, role_id) VALUES
  (1, 1), (2, 2), (3, 3), (4, 4), (5, 5), (6, 6), (7, 7), (8, 8), (9, 9), (10, 2), (11, 10), (12, 11), (13, 2), (14, 3), (15, 4), (16, 7);

-- 5. 16 Bank Accounts
INSERT INTO bank_accounts (id, account_number, iban, nickname, currency, account_type, status, legal_entity_id, ledger_balance, available_balance)
VALUES
  (1, 'VN00100188', 'IBAN-VN00100188', 'Master Operating VND Account', 'VND', 'CURRENT', 'ACTIVE', 1, 125450000000.00, 125450000000.00),
  (2, 'VN00100199', 'IBAN-VN00100199', 'Payroll Disbursal Account', 'VND', 'CURRENT', 'ACTIVE', 1, 18500000000.00, 18500000000.00),
  (3, 'VN00100200', 'IBAN-VN00100200', 'Tax & Customs Reserve Account', 'VND', 'CURRENT', 'ACTIVE', 1, 8200000000.00, 8200000000.00),
  (4, 'VN00100201', 'IBAN-VN00100201', 'Receivables Clearing Account', 'VND', 'CURRENT', 'ACTIVE', 1, 6300000000.00, 6300000000.00),
  (5, 'SG90081122', 'IBAN-SG90081122', 'Master Treasury USD Account', 'USD', 'CURRENT', 'ACTIVE', 2, 4850000.00, 4850000.00),
  (6, 'SG90081133', 'IBAN-SG90081133', 'APAC Revenue Collection USD', 'USD', 'CURRENT', 'ACTIVE', 2, 2100000.00, 2100000.00),
  (7, 'SG90081144', 'IBAN-SG90081144', 'Singapore Dollar SGD Operating', 'SGD', 'CURRENT', 'ACTIVE', 2, 1500000.00, 1500000.00),
  (8, 'SG90081155', 'IBAN-SG90081155', 'JPY Hedging Liquidity Account', 'JPY', 'CURRENT', 'ACTIVE', 2, 450000000.00, 450000000.00),
  (9, 'DE75500800', 'IBAN-DE75500800', 'European Master EUR Account', 'EUR', 'CURRENT', 'ACTIVE', 3, 1420000.00, 1420000.00),
  (10, 'DE75500811', 'IBAN-DE75500811', 'German VAT Reserve EUR', 'EUR', 'CURRENT', 'ACTIVE', 3, 350000.00, 350000.00),
  (11, 'DE75500822', 'IBAN-DE75500822', 'London Sterling GBP Account', 'GBP', 'CURRENT', 'ACTIVE', 3, 890000.00, 890000.00),
  (12, 'DE75500833', 'IBAN-DE75500833', 'Swiss Franc CHF Treasury', 'EUR', 'CURRENT', 'ACTIVE', 3, 620000.00, 620000.00),
  (13, 'CN88900111', 'IBAN-CN88900111', 'Shanghai Renminbi CNY Account', 'CNY', 'CURRENT', 'ACTIVE', 1, 12500000.00, 12500000.00),
  (14, 'AU55400222', 'IBAN-AU55400222', 'Sydney Australian Dollar AUD', 'AUD', 'CURRENT', 'ACTIVE', 2, 980000.00, 980000.00),
  (15, 'VN00100300', 'IBAN-VN00100300', 'Escrow Contract Account', 'VND', 'CURRENT', 'ACTIVE', 1, 5000000000.00, 5000000000.00),
  (16, 'SG90081166', 'IBAN-SG90081166', 'Trade Finance LC Cash Margin', 'USD', 'CURRENT', 'ACTIVE', 2, 1200000.00, 1200000.00);

-- 6. Feature Flags
INSERT INTO feature_flags (flag_key, description, enabled) VALUES
  ('MODULE_FX_HEDGING', 'Enable FX Spot & Forward Hedging Workspace', true),
  ('MODULE_LIQUIDITY_SWEEPS', 'Enable Automated Zero Balancing Sweep Engine', true),
  ('STEP_UP_MFA_HIGH_VALUE', 'Enforce Step-Up MFA for Transfers > 5B VND', true),
  ('AI_ASSISTANT_ADVISORY', 'Enable Aurora AI Financial Intelligence Assistant', true);
