# 06 - Interview Cram Guide

## 5-minute project pitch

"This repo is a minimal full-stack airline-style platform. Spring Boot owns booking data in PostgreSQL, a Go service consumes booking data to calculate loyalty priority, and Angular combines both APIs in one dashboard. The system is containerized with Docker Compose and validated by GitHub Actions CI jobs for Java, Go, and Angular."

If you skipped earlier chapters, read this first:

1. [Architecture Patterns and Principles](./08-architecture-patterns-principles.md)
2. [Spring + PostgreSQL](./02-backend-spring-postgres.md)
3. [Go Microservice](./03-go-microservice.md)
4. [Angular + TypeScript](./04-angular-frontend.md)
5. [Angular Dependency Injection](./07-angular-di.md)
6. [Clean Code Principles in This Repo](./09-clean-code-principles-in-this-repo.md)
7. [Docker + CI/CD](./05-devops-docker-ci.md)

## Core concepts you should be ready to explain

1. `Layered backend design`
2. `Database migration-first approach with Flyway`
3. `Service-to-service communication and timeout handling`
4. `Typed frontend API contracts`
5. `Test strategy by layer (unit vs web slice)`
6. `Containerized local environment`
7. `CI quality gates and shift-left testing`

## Likely interview questions and strong answers

### Why both Java and Go?

Use Java/Spring for rich enterprise ecosystem and DB-heavy domain, then Go for lean high-throughput edge services or utility APIs.

### Why Flyway + `ddl-auto=validate`?

Schema changes are explicit and versioned. You avoid accidental runtime schema drift and make DB changes reviewable.

### How do you keep services reliable?

Use timeouts, clear HTTP status translation, small focused handlers, and test doubles for deterministic unit tests.

### How do you avoid frontend-backend contract issues?

Use explicit TypeScript interfaces and keep API access centralized in one service class.

### What would you improve first for production?

- add authn/authz
- add observability (structured logs, tracing, metrics)
- add resilience patterns (retry/circuit breaker)
- add integration tests with ephemeral DB

## 90-minute practice plan

1. Run full stack (`docker compose up --build`).
2. Create a booking via Spring `POST /api/bookings`.
3. Fetch loyalty score for that booking via Go API.
4. Add one new field (e.g., `cabinClass`) end-to-end:
   - migration
   - entity/DTO
   - Go data model
   - Angular model/template
5. Update/add tests in each stack.

If you can do this cleanly, you can discuss implementation, testing, and DevOps tradeoffs confidently.
