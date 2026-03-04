# Beginner Documentation Path

Goal: help you understand this repo fast enough to explain it confidently in a technical interview.

## Recommended learning order (90-180 minutes)

### Phase 1: Foundations (understand the big picture first)

1. [System Overview](./01-system-overview.md)
2. [Architecture Patterns and Principles](./08-architecture-patterns-principles.md)

### Phase 2: Implementation tour (how this repo actually works)

3. [Spring + PostgreSQL](./02-backend-spring-postgres.md)
4. [Go Microservice](./03-go-microservice.md)
5. [Angular + TypeScript](./04-angular-frontend.md)
6. [Angular Dependency Injection](./07-angular-di.md)

### Phase 3: Engineering quality and delivery

7. [Clean Code Principles in This Repo](./09-clean-code-principles-in-this-repo.md)
8. [Docker + CI/CD](./05-devops-docker-ci.md)

### Phase 4: Interview preparation

9. [Interview Cram Guide](./06-interview-cram-guide.md)

## Why this order works

- You first build mental models (architecture and boundaries).
- Then you map those models to concrete code in each stack.
- Then you discuss code quality and delivery practices with context.
- Finally you practice concise interview communication.

## Fast run commands

```bash
# Run full stack
docker compose up --build

# Go tests
cd go-service && go test ./...

# Java tests
cd backend-java && mvn test

# Frontend tests
cd frontend-angular && npm install && npm test -- --watch=false
```

## Service URLs

- Spring API: `http://localhost:8080/api/bookings`
- Go API: `http://localhost:8081/api/loyalty/LH1234`
- Angular UI: `http://localhost:4200`
