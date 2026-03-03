# 01 - System Overview

## What this project simulates

A small airline-oriented system with:

- one core backend (`backend-java`) for bookings
- one supporting service (`go-service`) for loyalty priority
- one frontend (`frontend-angular`) for dashboard display
- one database (`postgres`) for persistence
- one pipeline (`.github/workflows/ci.yml`) for quality gates

This mirrors a common enterprise setup: multiple services, clear responsibilities, CI checks, and containers.

## Architecture at a glance

```mermaid
flowchart LR
    A[Angular Dashboard] --> B[Spring Booking API]
    A --> C[Go Loyalty API]
    C --> B
    B --> D[(PostgreSQL)]
```

## Request flow example

Use case: open UI and load `LH1234`.

1. Angular loads bookings from `GET /api/bookings` on Spring.
2. Angular loads loyalty score from `GET /api/loyalty/LH1234` on Go.
3. Go calls Spring `GET /api/bookings/LH1234`.
4. Spring reads booking from PostgreSQL and returns JSON.
5. Go computes priority and returns enriched response.
6. Angular renders both results.

## Key interview concept

`Single responsibility per component`:

- Spring owns persistent booking data.
- Go owns loyalty business logic and cross-service orchestration.
- Angular owns presentation and user-facing state.
