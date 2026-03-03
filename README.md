# JVTS Interview Study Monorepo

Minimal full-stack project to practice the exact topics from the job description:

- Java 21 + Spring Boot 3 + PostgreSQL
- Go microservice
- Angular + TypeScript frontend
- Containerization with Docker
- CI/CD with GitHub Actions

## Architecture

- `backend-java`: Booking API with Spring Boot and PostgreSQL persistence
- `go-service`: Loyalty/Priority API in Go consuming Java API
- `frontend-angular`: Angular dashboard consuming both APIs
- `docker-compose.yml`: local integration environment
- `.github/workflows/ci.yml`: pipeline with Java, Go, and Angular jobs

```mermaid
flowchart LR
    A[Angular Dashboard] --> B[Spring Booking API]
    A --> C[Go Loyalty API]
    C --> B
    B --> D[(PostgreSQL)]
```

## Why this is useful for interviews

This project covers the full "you build it, you run it, you fix it" loop:

1. Backend design and clean layering (`controller -> service -> repository`)
2. Frontend integration and typed API consumption
3. Unit testing in Java/Go/Angular
4. Database migrations with Flyway
5. Container orchestration and env-based config
6. CI checks that gate each stack separately

## Quick Start

### 1) Run integration stack

```bash
docker compose up --build
```

Services:

- Java API: `http://localhost:8080/api/bookings`
- Go API: `http://localhost:8081/api/loyalty/LH1234`
- Angular (if enabled in compose or run manually): `http://localhost:4200`

### 2) Run local tests (per stack)

```bash
# Go (no external deps)
cd go-service && go test ./...

# Java
cd backend-java && mvn test

# Angular
cd frontend-angular && npm install && npm test -- --watch=false
```

## Suggested interview exercises

1. Add pagination/filtering for bookings.
2. Add optimistic locking and explain concurrency tradeoffs.
3. Add retry/circuit-breaker between Go and Java service.
4. Add role-based authorization for write endpoints.
5. Add tracing/log correlation IDs across all services.
6. Extend pipeline with deploy stage and environment approvals.
