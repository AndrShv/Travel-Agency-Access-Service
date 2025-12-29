package com.example.project.clients;


import com.example.project.dto.TourDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@FeignClient(name = "tour-service", url = "${TOUR_SERVICE_URL}")
public interface TourClient {

    @GetMapping("/internal/tours")
    List<TourDto> getAllTours();

    @GetMapping("/internal/tours/{id}")
    TourDto getTourById(@PathVariable UUID id);

    @PostMapping("/internal/tours")
    TourDto createTour(@RequestBody TourDto tourDto);

    @PutMapping("/internal/tours/{id}")
    TourDto updateTour(@PathVariable UUID id, @RequestBody TourDto tourDto);

    @DeleteMapping("/internal/tours/{id}")
    void deleteTour(@PathVariable UUID id);
}

