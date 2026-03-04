# 09 - Clean Code Principles in This Repo

Best read after:

1. [Spring + PostgreSQL](./02-backend-spring-postgres.md)
2. [Go Microservice](./03-go-microservice.md)
3. [Angular + TypeScript](./04-angular-frontend.md)

## What "clean code" means in interviews

Clean code is code that is:

- easy to read
- easy to change
- hard to misuse
- easy to test

Interview framing:

"Clean code is primarily about reducing change risk and debugging cost."

## Principles and concrete examples

### 1) Single Responsibility Principle (SRP)

One unit should have one reason to change.

Where to find it:

- `BookingController` handles HTTP details only
- `BookingService` handles booking business rules only
- `BookingRepository` handles persistence access only
- `ApiService` handles frontend HTTP calls only

### 2) Meaningful names

Good names make code self-documenting.

Where to find it:

- `findByCode`, `create`, `getLoyaltyScore`, `BookingResponse`, `CreateBookingRequest`
- env vars such as `BOOKING_API_BASE_URL`, `REQUEST_TIMEOUT_MS`

### 3) Small, focused functions

Functions should do one clear thing.

Where to find it:

- Go `handleHealth`, `handleLoyalty`, `writeError`, `writeJSON`
- Java service methods split by use case: `findAll`, `findByCode`, `create`

### 4) Explicit error handling

Handle expected failure paths clearly.

Where to find it:

- Spring throws `ResponseStatusException` with explicit HTTP semantics
- Go returns `502` for downstream booking lookup failure
- Angular catches load failure and sets user-friendly error state

### 5) Contracts over implicit behavior

Prefer explicit API contracts.

Where to find it:

- Spring request/response DTOs
- TypeScript interfaces `Booking` and `LoyaltyScore`
- Go structs with JSON tags (`booking.Data`, `loyalty.Score`)

### 6) Testability by design

Code should be structured so tests are easy.

Where to find it:

- Go handler depends on interface `booking.Client`
- Angular test overrides `ApiService` provider with `useValue`
- Spring has service unit tests and controller slice tests

## Clean code habits to practice on this project

1. Keep new endpoint code in correct layer (controller/service/repository).
2. Add or update DTO/type definitions before wiring UI.
3. Add one failing test before the fix/change when practical.
4. Keep error messages specific and actionable.
5. Avoid hidden side effects in helpers.
6. Refactor long methods before adding more branches.

## Practical anti-patterns to avoid

### God classes

Symptom:

One class handles HTTP, business logic, and DB access.

Fix:

Split responsibilities as done in Spring module.

### Leaky abstractions

Symptom:

Frontend knows backend persistence details.

Fix:

Keep frontend bound to API contracts (`models.ts`), not DB entities.

### Primitive obsession

Symptom:

Magic strings/status values spread everywhere.

Fix:

Centralize domain values over time (enums/value objects) as project evolves.

### Weak error semantics

Symptom:

Everything returns generic 500 or vague errors.

Fix:

Map common failures explicitly (404, 409, 502, validation errors).

## How to spot clean code quickly (repo tour)

Run these commands in repo root:

```bash
# Check backend layering quickly
rg "class Booking(Controller|Service)|interface BookingRepository" backend-java/src/main/java

# Find DI usage in frontend
rg "inject\(|@Injectable|provideHttpClient" frontend-angular/src/app

# Find interface-based seam in Go
rg "type Client interface|NewHandler\(" go-service/internal go-service/cmd

# Find tests by layer
rg "@WebMvcTest|MockitoExtension|describe\(" backend-java/src/test frontend-angular/src/app go-service/internal
```

## Strong interview answers you can give

### "How do you keep code clean in a team?"

"I enforce layering, explicit contracts, and test seams. In this project, controllers stay thin, services hold business rules, adapters isolate network dependencies, and tests target each layer with the right scope."

### "What is your refactoring strategy?"

"I refactor in small safe steps: add characterization test, rename for clarity, extract focused functions, then separate responsibilities if a class has multiple reasons to change."
