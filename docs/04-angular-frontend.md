# 04 - Angular + TypeScript Frontend

## What to focus on

This frontend is intentionally small but shows core interview topics:

- typed API integration (`models.ts`)
- service abstraction (`api.service.ts`)
- dependency injection (`app.config.ts`, `api.service.ts`, `app.ts`)
- component state management (`signal`)
- async composition (`forkJoin`, `catchError`)
- template control flow (`@if`, `@for`)

If Angular DI is still new, read [07 - Angular Dependency Injection](./07-angular-di.md) directly after this page.

## How data is loaded

In `app.ts`:

1. `ngOnInit` starts two API calls in parallel.
2. `forkJoin` waits for both.
3. On success: signals are updated.
4. On failure: user-friendly error state is shown.

This demonstrates practical UI robustness, not just happy-path coding.

## Local vs container networking

- Local `ng serve` mode uses `proxy.conf.json`:
  - `/api/bookings -> localhost:8080`
  - `/api/loyalty -> localhost:8081`
- Docker mode uses `nginx.conf` and container service names:
  - `backend-java:8080`
  - `go-service:8081`

Interview angle: explain why reverse proxy avoids CORS complexity.

## Frontend test

`app.spec.ts` replaces `ApiService` with a test double.

Purpose:

- verify component creation
- verify title rendering
- avoid real backend dependency in unit tests
