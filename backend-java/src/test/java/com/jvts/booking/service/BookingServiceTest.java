package com.jvts.booking.service;

import com.jvts.booking.controller.CreateBookingRequest;
import com.jvts.booking.domain.Booking;
import com.jvts.booking.repository.BookingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @InjectMocks
    private BookingService bookingService;

    private CreateBookingRequest request;

    @BeforeEach
    void setUp() {
        request = new CreateBookingRequest("LH9999", "Test Passenger", "FRA", "LAX", "CONFIRMED");
    }

    @Test
    void createShouldReturnSavedBooking() {
        when(bookingRepository.findByBookingCode("LH9999")).thenReturn(Optional.empty());
        when(bookingRepository.save(any(Booking.class))).thenAnswer(invocation -> {
            Booking b = invocation.getArgument(0);
            b.setCreatedAt(Instant.now());
            return b;
        });

        var response = bookingService.create(request);

        assertThat(response.bookingCode()).isEqualTo("LH9999");
        assertThat(response.passengerName()).isEqualTo("Test Passenger");
    }

    @Test
    void createShouldRejectDuplicateBookingCode() {
        Booking existing = new Booking();
        existing.setBookingCode("LH9999");
        when(bookingRepository.findByBookingCode("LH9999")).thenReturn(Optional.of(existing));

        assertThatThrownBy(() -> bookingService.create(request))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("Booking code already exists");
    }
}
