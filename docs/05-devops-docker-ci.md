# 05 - Docker + CI/CD

## Docker Compose concepts in this repo

`docker-compose.yml` defines 4 services:

- `postgres`
- `backend-java`
- `go-service`
- `frontend-angular`

Important interview points:

- `depends_on` controls startup order
- healthcheck on Postgres prevents early backend boot
- env vars externalize config (12-factor style)

## Container build strategy

Each service has its own `Dockerfile`.

Patterns used:

- Java: multi-stage build (`maven` builder -> slim `jre` runtime)
- Go: compile static binary, run in distroless image
- Angular: node build stage + nginx runtime stage

These patterns reduce final image size and attack surface.

## CI pipeline (`.github/workflows/ci.yml`)

Three parallel jobs:

- Java job: `mvn test`
- Go job: `go test ./...`
- Angular job: install, build, unit test

Interview framing:

- parallel jobs reduce feedback time
- each stack has independent quality gate
- pull requests are blocked by failing tests/builds
