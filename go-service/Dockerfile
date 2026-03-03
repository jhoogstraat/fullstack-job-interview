FROM golang:1.26-alpine AS build
WORKDIR /workspace
COPY go.mod ./
RUN go mod download
COPY . .
RUN CGO_ENABLED=0 GOOS=linux GOARCH=amd64 go build -o /out/go-service ./cmd/api

FROM gcr.io/distroless/static-debian12
COPY --from=build /out/go-service /go-service
EXPOSE 8081
ENTRYPOINT ["/go-service"]
