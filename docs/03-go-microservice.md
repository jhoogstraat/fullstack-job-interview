# 03 - Go Microservice

## Responsibility

`go-service` is a lightweight API that enriches booking data into a loyalty priority score.

It demonstrates:

- service-to-service HTTP call
- simple domain logic (`loyalty.Calculate`)
- explicit timeout and env-based configuration

## Main flow

1. `main.go` reads env vars (`PORT`, `BOOKING_API_BASE_URL`, `REQUEST_TIMEOUT_MS`).
2. It builds a booking HTTP client.
3. It registers routes in a `http.ServeMux`.
4. `GET /api/loyalty/{bookingCode}` fetches booking from Spring.
5. It returns computed score JSON.

## Why this is interview-relevant

This is a realistic microservice pattern:

- one service owns source data (Spring)
- another consumes and transforms data (Go)
- failure on downstream call is translated to `502 Bad Gateway`

## Testing approach

`handler_test.go` uses a fake client instead of network calls.

This proves:

- success path (`200`)
- downstream failure path (`502`)

Interview framing: dependency inversion (`booking.Client` interface) makes the handler testable.
