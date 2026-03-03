.PHONY: up down test-go test-java test-frontend

up:
	docker compose up --build

down:
	docker compose down -v

test-go:
	cd go-service && go test ./...

test-java:
	cd backend-java && mvn test

test-frontend:
	cd frontend-angular && npm install && npm test -- --watch=false
