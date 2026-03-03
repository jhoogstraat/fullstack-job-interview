package server

import (
	"context"
	"errors"
	"net/http"
	"net/http/httptest"
	"testing"

	"github.com/jvts/interview/go-service/internal/booking"
)

type fakeBookingClient struct {
	payload booking.Data
	err     error
}

func (f fakeBookingClient) GetBooking(_ context.Context, _ string) (booking.Data, error) {
	if f.err != nil {
		return booking.Data{}, f.err
	}
	return f.payload, nil
}

func TestHandleLoyaltySuccess(t *testing.T) {
	handler := NewHandler(fakeBookingClient{payload: booking.Data{
		BookingCode: "LH1234",
		Origin:      "FRA",
		Destination: "JFK",
		Status:      "CHECKED_IN",
	}})

	mux := http.NewServeMux()
	handler.RegisterRoutes(mux)

	request := httptest.NewRequest(http.MethodGet, "/api/loyalty/LH1234", nil)
	response := httptest.NewRecorder()

	mux.ServeHTTP(response, request)

	if response.Code != http.StatusOK {
		t.Fatalf("expected status 200 but got %d", response.Code)
	}
}

func TestHandleLoyaltyFailure(t *testing.T) {
	handler := NewHandler(fakeBookingClient{err: errors.New("downstream unavailable")})

	mux := http.NewServeMux()
	handler.RegisterRoutes(mux)

	request := httptest.NewRequest(http.MethodGet, "/api/loyalty/LH1234", nil)
	response := httptest.NewRecorder()

	mux.ServeHTTP(response, request)

	if response.Code != http.StatusBadGateway {
		t.Fatalf("expected status 502 but got %d", response.Code)
	}
}
