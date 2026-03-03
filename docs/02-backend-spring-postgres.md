# 02 - Spring + PostgreSQL

## Folder map

- `backend-java/src/main/java/.../controller`: HTTP endpoints
- `backend-java/src/main/java/.../service`: business logic
- `backend-java/src/main/java/.../repository`: DB access abstraction
- `backend-java/src/main/resources/db/migration`: schema + seed migrations
- `backend-java/src/test`: unit/web tests

## Central layering pattern

The repo uses a classic clean flow:

`Controller -> Service -> Repository -> PostgreSQL`

Why interviewers like this:

- easy to test each layer
- clear place for business rules
- thin controllers and reusable services

## Endpoint overview

- `GET /api/bookings`: list bookings
- `GET /api/bookings/{bookingCode}`: one booking by business key
- `POST /api/bookings`: create booking (with validation)

Defined in `BookingController`.

## Data and migrations

Schema is created by Flyway SQL migration files:

- `V1__create_bookings_table.sql`: table and constraints
- `V2__seed_data.sql`: initial sample data

Important setting in `application.yml`:

- `spring.jpa.hibernate.ddl-auto=validate`

This means Hibernate checks schema consistency but does not auto-create tables in prod style. Flyway is the source of truth.

## Business rule examples

In `BookingService`:

- duplicate `bookingCode` returns `409 CONFLICT`
- missing booking returns `404 NOT FOUND`
- record mapping stays internal, response DTO is explicit

These are exactly the type of decisions interviewers ask you to justify.

## Testing style

- `BookingServiceTest`: unit tests with mocked repository (fast business rule checks)
- `BookingControllerTest`: web slice tests using `@WebMvcTest` and `MockMvc`

Key message for interviews: you do not need full integration tests for every behavior; you isolate test types.
