package com.jvts.booking.service;

import com.jvts.booking.controller.BookingResponse;
import com.jvts.booking.controller.CreateBookingRequest;
import com.jvts.booking.domain.Booking;
import com.jvts.booking.repository.BookingRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public List<BookingResponse> findAll() {
        return bookingRepository.findAll().stream().map(this::toResponse).toList();
    }

    public BookingResponse findByCode(String bookingCode) {
        Booking booking = bookingRepository.findByBookingCode(bookingCode)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Booking not found: " + bookingCode));
        return toResponse(booking);
    }

    public BookingResponse create(CreateBookingRequest request) {
        bookingRepository.findByBookingCode(request.bookingCode()).ifPresent(existing -> {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Booking code already exists: " + request.bookingCode());
        });

        Booking booking = new Booking();
        booking.setBookingCode(request.bookingCode());
        booking.setPassengerName(request.passengerName());
        booking.setOrigin(request.origin());
        booking.setDestination(request.destination());
        booking.setStatus(request.status());
        booking.setCreatedAt(Instant.now());

        return toResponse(bookingRepository.save(booking));
    }

    private BookingResponse toResponse(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getBookingCode(),
                booking.getPassengerName(),
                booking.getOrigin(),
                booking.getDestination(),
                booking.getStatus(),
                booking.getCreatedAt()
        );
    }
}
