package loyalty

import "github.com/jvts/interview/go-service/internal/booking"

type Score struct {
	BookingCode  string `json:"bookingCode"`
	Priority     string `json:"priority"`
	Reason       string `json:"reason"`
	BonusMiles   int    `json:"bonusMiles"`
	RouteSegment string `json:"routeSegment"`
}

func Calculate(bookingData booking.Data) Score {
	priority := "LOW"
	reason := "Standard itinerary"
	bonus := 200

	switch bookingData.Status {
	case "CHECKED_IN":
		priority = "HIGH"
		reason = "Passenger already checked in"
		bonus = 700
	case "CONFIRMED":
		priority = "MEDIUM"
		reason = "Booking confirmed but not checked in"
		bonus = 400
	}

	return Score{
		BookingCode:  bookingData.BookingCode,
		Priority:     priority,
		Reason:       reason,
		BonusMiles:   bonus,
		RouteSegment: bookingData.Origin + "-" + bookingData.Destination,
	}
}
