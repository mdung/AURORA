# Brevo Email Integration Guide

## Overview
AURORA incorporates Brevo (Sendinblue) HTTP API integration for transactional banking emails (Password resets, payment submission alerts, approval notifications).

## Setup Steps
1. Create a free account at [Brevo](https://www.brevo.com).
2. Generate an API Key under **SMTP & API -> API Keys**.
3. Set environment variables:
   ```bash
   BREVO_API_KEY=xkeysib-YOUR-API-KEY
   BREVO_SENDER_EMAIL=noreply@yourdomain.com
   BREVO_SENDER_NAME=AURORA Corporate Banking
   ```
4. If `BREVO_API_KEY` is omitted, AURORA automatically activates the `DevEmailAdapter`, which logs complete transactional email contents to the application console without crashing.
