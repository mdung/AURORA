.PHONY: dev test build seed docker-up docker-down help

help:
	@echo "AURORA Corporate Banking OS Commands:"
	@echo "  make dev-backend   - Launch Spring Boot backend"
	@echo "  make dev-frontend  - Launch React Vite frontend"
	@echo "  make test          - Run backend test suite"
	@echo "  make build         - Compile backend & frontend production bundles"
	@echo "  make docker-up     - Launch PostgreSQL & full platform via Docker Compose"
	@echo "  make docker-down   - Stop Docker containers"

dev-backend:
	cd backend && mvn spring-boot:run

dev-frontend:
	cd frontend && npm run dev

test:
	cd backend && mvn test

build:
	cd backend && mvn clean package -DskipTests
	cd frontend && npm run build

docker-up:
	docker compose up -d

docker-down:
	docker compose down
