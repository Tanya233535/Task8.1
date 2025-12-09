package com.example.tour.controller;

import com.example.tour.model.Tour;
import com.example.tour.repository.TourRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tours")
public class TourRestController {

    private final TourRepository tourRepository;

    public TourRestController(TourRepository tourRepository) {
        this.tourRepository = tourRepository;
    }

    @GetMapping
    public List<Tour> getAll() {
        return tourRepository.findAll();
    }

    @PostMapping
    public Tour add(@RequestBody Tour tour) {
        return tourRepository.save(tour);
    }

    @PutMapping("/{id}")
    public Tour update(@PathVariable Long id, @RequestBody Tour data) {
        Tour tour = tourRepository.findById(id).orElseThrow();
        tour.setDestination(data.getDestination());
        tour.setPrice(data.getPrice());
        tour.setDepartureDate(data.getDepartureDate());
        return tourRepository.save(tour);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        tourRepository.deleteById(id);
    }
}
