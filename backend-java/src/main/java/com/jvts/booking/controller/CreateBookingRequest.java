package com.jvts.booking.controller;

import jakarta.validation.constraints.NotBlank;

public record CreateBookingRequest(
        @NotBlank String bookingCode,
        @NotBlank String passengerName,
        @NotBlank String origin,
        @NotBlank String destination,
        @NotBlank String status
) {
}
