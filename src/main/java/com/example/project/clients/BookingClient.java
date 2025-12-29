package com.example.project.clients;


import com.example.project.dto.BookingDto;
import com.example.project.enums.BookingStatus;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@FeignClient(name = "booking-service", url = "${BOOKING_SERVICE_URL}")
public interface BookingClient {

    @GetMapping("/internal/bookings")
    List<BookingDto> getAllBookings();

    @GetMapping("/internal/bookings/{id}")
    BookingDto getBookingById(@PathVariable UUID id);

    @PostMapping("/internal/bookings")
    BookingDto createBooking(@RequestBody BookingDto bookingDto);

    @PutMapping("/internal/bookings/{id}")
    BookingDto updateBooking(@PathVariable UUID id, @RequestBody BookingDto bookingDto);

    @PutMapping("/internal/bookings/{id}/status")
    BookingDto updateBookingStatus(@PathVariable UUID id, @RequestParam BookingStatus status);

    @DeleteMapping("/internal/bookings/{id}")
    void deleteBooking(@PathVariable UUID id);
}

