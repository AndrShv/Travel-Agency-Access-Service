package com.example.project.clients;

import com.example.project.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@FeignClient(name = "auth-service", url = "${AUTH_SERVICE_URL}")
public interface AuthClient {

    @GetMapping("/internal/users")
    List<UserDTO> getAllUsers();

    @PutMapping("/internal/users/{id}/role")
    void changeRole(@PathVariable UUID id,
                    @RequestParam String role);

    @DeleteMapping("/internal/users/{id}")
    void deleteUser(@PathVariable UUID id);
}

