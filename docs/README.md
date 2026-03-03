# Beginner Documentation Path

Goal: help you understand this repo fast enough to explain it confidently in a technical interview.

## Suggested order (60-120 minutes)

1. [System Overview](./01-system-overview.md)
2. [Spring + PostgreSQL](./02-backend-spring-postgres.md)
3. [Go Microservice](./03-go-microservice.md)
4. [Angular + TypeScript](./04-angular-frontend.md)
5. [Docker + CI/CD](./05-devops-docker-ci.md)
6. [Interview Cram Guide](./06-interview-cram-guide.md)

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
