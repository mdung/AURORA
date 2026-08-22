# AURORA — Production Deployment Guide

## Docker Compose Deployment

1. Configure production environment variables in `.env`:
   ```bash
   DB_HOST=postgres
   DB_PORT=5432
   DB_NAME=auroradb
   DB_USERNAME=aurora
   DB_PASSWORD=YOUR_STRONG_PASSWORD
   JWT_SECRET=YOUR_64_CHAR_HEX_SECRET
   BREVO_API_KEY=xkeysib-YOUR-PRODUCTION-KEY
   AI_PROVIDER=openai
   OPENAI_API_KEY=sk-proj-YOUR-KEY
   ```

2. Spin up containers:
   ```bash
   docker compose up -d --build
   ```

3. Healthcheck verification:
   * Backend Actuator: `http://localhost:8080/actuator/health`
   * Frontend Nginx: `http://localhost:5173`
