package com.jvts.booking.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jvts.booking.service.BookingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookingController.class)
class BookingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private BookingService bookingService;

    @Test
    void shouldListBookings() throws Exception {
        BookingResponse response = new BookingResponse(
                1L,
                "LH1234",
                "Max Mustermann",
                "FRA",
                "JFK",
                "CONFIRMED",
                Instant.now()
        );

        when(bookingService.findAll()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/bookings"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].bookingCode").value("LH1234"));
    }

    @Test
    void shouldCreateBooking() throws Exception {
        CreateBookingRequest request = new CreateBookingRequest(
                "LH0001",
                "Jane Doe",
                "FRA",
                "BOS",
                "CONFIRMED"
        );

        BookingResponse response = new BookingResponse(
                99L,
                "LH0001",
                "Jane Doe",
                "FRA",
                "BOS",
                "CONFIRMED",
                Instant.now()
        );

        when(bookingService.create(any(CreateBookingRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.bookingCode").value("LH0001"));
    }
}
