package server

import (
	"encoding/json"
	"net/http"
	"strings"

	"github.com/jvts/interview/go-service/internal/booking"
	"github.com/jvts/interview/go-service/internal/loyalty"
)

type Handler struct {
	bookingClient booking.Client
}

func NewHandler(bookingClient booking.Client) *Handler {
	return &Handler{bookingClient: bookingClient}
}

func (h *Handler) RegisterRoutes(mux *http.ServeMux) {
	mux.HandleFunc("GET /healthz", h.handleHealth)
	mux.HandleFunc("GET /api/loyalty/{bookingCode}", h.handleLoyalty)
}

func (h *Handler) handleHealth(writer http.ResponseWriter, _ *http.Request) {
	writeJSON(writer, http.StatusOK, map[string]string{"status": "ok"})
}

func (h *Handler) handleLoyalty(writer http.ResponseWriter, request *http.Request) {
	bookingCode := strings.TrimSpace(request.PathValue("bookingCode"))
	if bookingCode == "" {
		writeError(writer, http.StatusBadRequest, "bookingCode is required")
		return
	}

	bookingData, err := h.bookingClient.GetBooking(request.Context(), bookingCode)
	if err != nil {
		writeError(writer, http.StatusBadGateway, "booking lookup failed")
		return
	}

	writeJSON(writer, http.StatusOK, loyalty.Calculate(bookingData))
}

func writeJSON(writer http.ResponseWriter, status int, payload any) {
	writer.Header().Set("Content-Type", "application/json")
	writer.WriteHeader(status)
	_ = json.NewEncoder(writer).Encode(payload)
}

func writeError(writer http.ResponseWriter, status int, message string) {
	writeJSON(writer, status, map[string]string{"error": message})
}
