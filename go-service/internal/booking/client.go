package booking

import (
	"context"
	"encoding/json"
	"fmt"
	"net/http"
	"time"
)

type Data struct {
	BookingCode string `json:"bookingCode"`
	Origin      string `json:"origin"`
	Destination string `json:"destination"`
	Status      string `json:"status"`
}

type Client interface {
	GetBooking(ctx context.Context, bookingCode string) (Data, error)
}

type HTTPClient struct {
	baseURL    string
	httpClient *http.Client
}

func NewHTTPClient(baseURL string, timeout time.Duration) *HTTPClient {
	return &HTTPClient{
		baseURL: baseURL,
		httpClient: &http.Client{
			Timeout: timeout,
		},
	}
}

func (c *HTTPClient) GetBooking(ctx context.Context, bookingCode string) (Data, error) {
	url := fmt.Sprintf("%s/api/bookings/%s", c.baseURL, bookingCode)
	request, err := http.NewRequestWithContext(ctx, http.MethodGet, url, nil)
	if err != nil {
		return Data{}, err
	}

	response, err := c.httpClient.Do(request)
	if err != nil {
		return Data{}, err
	}
	defer response.Body.Close()

	if response.StatusCode != http.StatusOK {
		return Data{}, fmt.Errorf("booking API returned status %d", response.StatusCode)
	}

	var payload Data
	if err := json.NewDecoder(response.Body).Decode(&payload); err != nil {
		return Data{}, err
	}
	return payload, nil
}
