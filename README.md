
# Loan Management Platform (Spring Boot + React + PostgreSQL)

Microservices platform that simulates loan application workflows: borrower validation, credit scoring, loan creation, and payment tracking.

## Stack
- **Backend:** Java 21, Spring Boot 3, JPA/Hibernate, Flyway, Bean Validation, JWT Security, Micrometer + Prometheus, Testcontainers, OpenAPI
- **Frontend:** React (Vite + TypeScript), React Query, Tailwind
- **Infra:** Docker, Docker Compose (local), PostgreSQL
- **CI/CD:** GitHub Actions (build, test, Docker image build)

## Services
- `borrower-service` — CRUD of borrowers, basic validation
- `scoring-service` — synchronous credit scoring (stateless)
- `loan-service` — creates loans, calls `scoring-service`, persists loans
- `payment-service` — records payments against loans
- `frontend` — simple UI to create borrower & loan and list loans

Each service has its own DB schema (Flyway) to model microservice boundaries.

## Quick Start (Local)
Requirements: Docker, Docker Compose v2, ports 3000/8081-8084/9090 available.

```bash
# 1) Start backend & DBs
docker compose up --build -d

# 2) Start frontend (in another terminal)
docker compose up -d frontend

# 3) Open UI
open http://localhost:3000
```

> Prometheus scrapes metrics at `http://localhost:9090`. Each service exposes `/actuator/prometheus` and OpenAPI at `/swagger-ui.html`.

## Local Dev (without Docker)
- Install JDK 21 and Node 20+
- For each service under `services/*-service`, run:
  ```bash
  ./mvnw spring-boot:run
  ```
- For UI, under `frontend`, run:
  ```bash
  npm i
  npm run dev
  ```

## Security
A simple JWT setup (HS256) is used for illustration. In production, integrate an IdP (e.g., Cognito/Keycloak/Okta) and rotate secrets securely.

## CI/CD
GitHub Actions workflow (`.github/workflows/ci.yml`) runs tests (including Testcontainers), builds Docker images. Add your registry/push if desired.

---

**Demo credentials** (not for prod):
- Default auth header: `Authorization: Bearer demo-token` (UI injects this automatically)
- The backend checks signature but accepts a known demo token generated via the shared secret.

