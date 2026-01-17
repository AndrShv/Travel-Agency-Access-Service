package com.example.project.controller;


import com.example.project.clients.AuthClient;
import com.example.project.clients.BookingClient;
import com.example.project.clients.TourClient;
import com.example.project.dto.BookingDto;
import com.example.project.dto.TourDto;
import com.example.project.dto.UserDTO;
import com.example.project.interfaces.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@Controller
@RequestMapping("/manager")
@RequiredArgsConstructor
public class ManagerController {

    private final TourClient tourClient;
    private final AuthClient authClient;
    private final BookingClient bookingClient;
    private final MessageService messagingService;


    @GetMapping("/tours")
    public String getAllTours(Model model) {
        model.addAttribute("tours", tourClient.getAllTours());
        return "manager/tours";
    }

    @ResponseBody
    @DeleteMapping("/tours/{id}")
    public ResponseEntity<?> deleteTour(@PathVariable UUID id) {
        try {
            tourClient.deleteTour(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Failed to delete tour: " + e.getMessage());
        }
    }


    @GetMapping("/edit/{id}")
    public String editTourForm(@PathVariable UUID id, Model model) {
        model.addAttribute("tour", tourClient.getTourById(id));
        return "manager/tour-edit";
    }


    @GetMapping("/users")
    public String searchUser(@RequestParam(required = false) String query, Model model) {
        if (query != null && !query.isEmpty()) {
            List<UserDTO> users = authClient.getAllUsers();
            UserDTO foundUser = users.stream()
                    .filter(u -> u.getEmail().equalsIgnoreCase(query) || u.getUsername().equalsIgnoreCase(query))
                    .findFirst()
                    .orElse(null);

            if (foundUser != null) {
                model.addAttribute("userFound", true);
                model.addAttribute("foundUser", foundUser);
            } else {
                model.addAttribute("userFound", false);
            }
        }
        return "manager/users";
    }


    @GetMapping("/tours/new")
    public String showCreateTourForm(Model model) {
        model.addAttribute("tour", new TourDto());
        return "manager/tour-form";
    }


    @PostMapping("/tours")
    public String saveNewTour(@ModelAttribute("tour") TourDto tourDto) {
        tourClient.createTour(tourDto);
        return "redirect:/manager/tours";
    }

    @GetMapping("/tours/edit/{id}")
    public String showEditTourForm(@PathVariable UUID id, Model model) {
        model.addAttribute("tour", tourClient.getTourById(id));
        return "manager/tour-form";
    }

    @PostMapping("/tours/save")
    public String saveTour(@ModelAttribute("tour") TourDto tourDto) {
        if (tourDto.getId() != null) {
            tourClient.updateTour(tourDto.getId(), tourDto);
        } else {
            tourClient.createTour(tourDto);
        }
        return "redirect:/manager/tours";
    }


    @PostMapping("/tours/update/{id}")
    public String updateTour(@PathVariable UUID id, @ModelAttribute TourDto tourDto) {
        try {
            tourClient.updateTour(id, tourDto);
            return "redirect:/manager/tours";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/manager/tours?error=true";
        }
    }


    @GetMapping("/message")
    public String writeToUser() {
        return "manager/message";
    }

    @PostMapping("/message/send")
    public String sendMessage(@RequestParam String recipientEmail,
                              @RequestParam String messageSubject,
                              @RequestParam String messageContent,
                              org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
        try {
            messagingService.sendEmail(recipientEmail, messageSubject, messageContent);
            redirectAttributes.addFlashAttribute("successMessage", "Message sent successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Failed to send message.");
        }

        return "redirect:/manager/message";
    }
}

