package main

import (
	"log"
	"net/http"
	"os"
	"strconv"
	"time"

	"github.com/jvts/interview/go-service/internal/booking"
	"github.com/jvts/interview/go-service/internal/server"
)

func main() {
	port := envOrDefault("PORT", "8081")
	baseURL := envOrDefault("BOOKING_API_BASE_URL", "http://localhost:8080")
	timeoutMS := envIntOrDefault("REQUEST_TIMEOUT_MS", 1500)

	client := booking.NewHTTPClient(baseURL, time.Duration(timeoutMS)*time.Millisecond)
	handler := server.NewHandler(client)

	mux := http.NewServeMux()
	handler.RegisterRoutes(mux)

	addr := ":" + port
	log.Printf("go-service listening on %s (booking-api=%s)", addr, baseURL)
	if err := http.ListenAndServe(addr, mux); err != nil {
		log.Fatalf("server failed: %v", err)
	}
}

func envOrDefault(key, fallback string) string {
	value := os.Getenv(key)
	if value == "" {
		return fallback
	}
	return value
}

func envIntOrDefault(key string, fallback int) int {
	value := os.Getenv(key)
	if value == "" {
		return fallback
	}

	parsed, err := strconv.Atoi(value)
	if err != nil {
		return fallback
	}
	return parsed
}
