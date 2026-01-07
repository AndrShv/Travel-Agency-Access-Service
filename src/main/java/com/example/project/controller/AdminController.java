package com.example.project.controller;

import com.example.project.clients.AuthClient;
import com.example.project.clients.BookingClient;
import com.example.project.clients.TourClient;
import com.example.project.dto.BookingDto;
import com.example.project.dto.TourDto;
import com.example.project.dto.UserDTO;
import com.example.project.enums.BookingStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminController {

    private final TourClient tourClient;
    private final AuthClient authClient;
    private final BookingClient bookingClient;

    // ----------------- DASHBOARD -----------------
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        List<TourDto> tours = tourClient.getAllTours();
        List<UserDTO> users = authClient.getAllUsers();
        List<BookingDto> bookings = bookingClient.getAllBookings();

        log.info("Tours: {}", tours);
        log.info("Users: {}", users);
        log.info("Bookings: {}", bookings);

        model.addAttribute("tours", tours);
        model.addAttribute("totalUsers", users.size());
        model.addAttribute("activeTours", tours.size());
        long bookingsLastMonth = bookings.stream()
                .filter(b -> b.getBookingDate() != null)
                .filter(b -> b.getBookingDate().isAfter(java.time.LocalDate.now().minusMonths(1)))
                .count();
        model.addAttribute("bookingsLastMonth", bookingsLastMonth);

        return "admin/dashboard";
    }

    // ----------------- USERS -----------------
    @GetMapping("/users")
    public String users(Model model) {
        List<UserDTO> users = authClient.getAllUsers();
        model.addAttribute("users", users);
        return "admin/users";
    }

    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable UUID id) {
        authClient.deleteUser(id);
        return "redirect:/admin/users";
    }

    @PostMapping("/users/role/{id}")
    public String changeRole(@PathVariable UUID id, @RequestParam String role) {
        authClient.changeRole(id, role);
        return "redirect:/admin/users";
    }

    // ----------------- TOURS -----------------
    @GetMapping("/tours")
    public String tours(Model model) {
        List<TourDto> tours = tourClient.getAllTours();
        model.addAttribute("tours", tours);
        return "admin/tours";
    }

    @PostMapping("/tours/delete/{id}")
    public String deleteTour(@PathVariable UUID id) {
        tourClient.deleteTour(id);
        return "redirect:/admin/tours";
    }

    @PostMapping("/tours/update/{id}")
    public String updateTour(@PathVariable UUID id, @ModelAttribute TourDto tourDto) {
        tourClient.updateTour(id, tourDto);
        return "redirect:/admin/tours";
    }

    // ----------------- BOOKINGS -----------------
    @GetMapping("/bookings")
    @ResponseBody
    public List<BookingDto> getAllBookings() {
        return bookingClient.getAllBookings();
    }

    @PostMapping("/bookings")
    @ResponseBody
    public BookingDto createBooking(@RequestBody BookingDto bookingDto) {
        return bookingClient.createBooking(bookingDto);
    }

    @PutMapping("/bookings/{id}")
    @ResponseBody
    public BookingDto updateBooking(@PathVariable UUID id, @RequestBody BookingDto bookingDto) {
        return bookingClient.updateBooking(id, bookingDto);
    }

    @PutMapping("/bookings/{id}/status")
    @ResponseBody
    public BookingDto updateBookingStatus(@PathVariable UUID id, @RequestParam BookingStatus status) {
        return bookingClient.updateBookingStatus(id, status);
    }

    @DeleteMapping("/bookings/{id}")
    @ResponseBody
    public void deleteBooking(@PathVariable UUID id) {
        bookingClient.deleteBooking(id);
    }
}
