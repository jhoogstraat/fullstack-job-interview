package com.jvts.booking.controller;

import java.time.Instant;

public record BookingResponse(
        Long id,
        String bookingCode,
        String passengerName,
        String origin,
        String destination,
        String status,
        Instant createdAt
) {
}
