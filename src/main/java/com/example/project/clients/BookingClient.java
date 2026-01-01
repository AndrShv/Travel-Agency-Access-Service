package com.example.project.clients;


import com.example.project.dto.BookingDto;
import com.example.project.enums.BookingStatus;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@FeignClient(name = "booking-service", url = "${BOOKING_SERVICE_URL}")
public interface BookingClient {

    @GetMapping("/api/bookings")
    List<BookingDto> getAllBookings();

    @GetMapping("/api/bookings/{id}")
    BookingDto getBookingById(@PathVariable UUID id);

    @PostMapping("/api/bookings")
    BookingDto createBooking(@RequestBody BookingDto bookingDto);

    @PutMapping("/api/bookings/{id}")
    BookingDto updateBooking(@PathVariable UUID id, @RequestBody BookingDto bookingDto);

    @PutMapping("/api/bookings/{id}/status")
    BookingDto updateBookingStatus(@PathVariable UUID id, @RequestParam BookingStatus status);

    @DeleteMapping("/api/bookings/{id}")
    void deleteBooking(@PathVariable UUID id);
}

