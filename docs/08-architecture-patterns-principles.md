# 08 - Software Architecture Fundamentals for Interviews

Best read before implementation details:

1. [Spring + PostgreSQL](./02-backend-spring-postgres.md)
2. [Go Microservice](./03-go-microservice.md)
3. [Angular + TypeScript](./04-angular-frontend.md)

## Goal of architecture (simple definition)

Software architecture is the set of high-impact design decisions about:

- system structure
- responsibility boundaries
- communication between parts
- quality attributes (reliability, maintainability, scalability, security)

Interview framing:

"Architecture is how we organize code and services so change stays safe and predictable over time."

## Architecture styles you should know

### Layered architecture

Typical backend layers:

- API/controller layer
- business/service layer
- data/repository layer

In this repo:

- controller: `backend-java/src/main/java/com/jvts/booking/controller`
- service: `backend-java/src/main/java/com/jvts/booking/service`
- repository: `backend-java/src/main/java/com/jvts/booking/repository`

### Microservice architecture (small scale)

Each service has one clear responsibility and communicates over HTTP.

In this repo:

- Spring service owns booking persistence and booking APIs
- Go service owns loyalty priority calculation and calls Spring
- Angular composes both APIs for the UI

Important interview nuance:

This repo is not "microservices at any cost". It is a focused example of splitting responsibilities where it makes sense.

### Client-server frontend architecture

Frontend is a separate application consuming backend APIs.

In this repo:

- Angular has typed API models and service abstraction
- It does not access DB directly

## Architecture principles (and where they appear here)

### Separation of concerns

Each module should do one kind of work.

In this repo:

- Spring: persistence + booking domain rules
- Go: enrichment/orchestration logic
- Angular: presentation and user state

### High cohesion

Things that change together are kept together.

In this repo:

- booking business logic sits in `BookingService`
- loyalty rules sit in `go-service/internal/loyalty/service.go`

### Low coupling

Components depend on contracts, not concrete internals.

In this repo:

- Go handler depends on `booking.Client` interface, not a concrete HTTP type
- Angular component depends on `ApiService`, not on `HttpClient` directly

### Dependency inversion

High-level code should depend on abstractions.

In this repo:

- Go handler receives `booking.Client`
- Angular tests replace `ApiService` provider with `useValue`

### Explicit boundaries

External systems should be behind adapters/clients.

In this repo:

- `go-service/internal/booking/client.go` is a boundary adapter to Spring API
- database boundary is behind Spring Data `BookingRepository`

## Common architecture patterns in this project

### Service layer pattern

`BookingService` contains booking rules and error mapping, not controllers.

### Repository pattern

`BookingRepository extends JpaRepository` abstracts CRUD and query methods.

### DTO pattern

Spring API uses request/response records (`CreateBookingRequest`, `BookingResponse`).

### Composition root pattern

A composition root is where objects are wired.

In this repo:

- Go: `cmd/api/main.go` wires client, handler, and routes
- Angular: `app.config.ts` wires app-level providers

## Architectural tradeoffs to discuss in interviews

### Why two backend services?

Pros:

- clearer domain ownership
- polyglot flexibility
- independent deployment potential

Cons:

- network failure modes
- observability complexity
- more operational overhead

Strong answer style:

"I split when responsibilities and scaling characteristics differ enough to justify operational cost."

### Why SQL migrations instead of auto schema generation?

Pros:

- reproducible DB evolution
- reviewable changes
- safer production behavior

Tradeoff:

- extra migration discipline required

## Quick architecture smell checklist

Use this checklist when reviewing code:

1. Are controllers thin and free of business logic?
2. Are business rules centralized in services/domain modules?
3. Are external dependencies hidden behind interfaces/adapters?
4. Are API contracts explicit (DTO/types), not leaked entities?
5. Are failures mapped to meaningful statuses/messages?
6. Are test seams obvious (can dependencies be replaced in tests)?

## 60-second interview answer template

"I designed the system around clear boundaries. Spring owns booking data with layered architecture and Flyway-managed schema. A small Go service calls Spring and adds loyalty scoring logic, showing service-to-service communication and timeout handling. Angular consumes both APIs through a typed service layer and dependency injection. CI runs each stack independently to keep feedback fast and quality gates explicit."
