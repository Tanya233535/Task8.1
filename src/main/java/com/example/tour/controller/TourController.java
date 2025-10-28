package com.example.tour.controller;
import com.example.tour.model.Tour;
import com.example.tour.repository.TourRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
public class TourController {


    private final TourRepository tourRepository;


    public TourController(TourRepository tourRepository) {
        this.tourRepository = tourRepository;
    }


    @GetMapping({"/", "/tours"})
    public String listTours(Model model) {
        model.addAttribute("tours", tourRepository.findAll());
        model.addAttribute("tour", new Tour());
        return "list";
    }


    // Добавление тура с проверкой ошибок
    @PostMapping("/tours")
    public String addTour(@Valid @ModelAttribute Tour tour, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("tours", tourRepository.findAll());
            return "list"; // если ошибки — показать ту же страницу с сообщениями
        }
        tourRepository.save(tour);
        return "redirect:/tours";
    }


    @GetMapping("/tours/edit/{id}")
    public String editTour(@PathVariable Long id, Model model) {
        Tour tour = tourRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid tour Id:" + id));
        model.addAttribute("tour", tour);
        return "edit";
    }


    @PostMapping("/tours/update/{id}")
    public String updateTour(@PathVariable Long id, @Valid @ModelAttribute Tour tour, BindingResult result) {
        if (result.hasErrors()) {
            return "edit";
        }
        Tour existing = tourRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid tour Id:" + id));
        existing.setDestination(tour.getDestination());
        existing.setPrice(tour.getPrice());
        existing.setDepartureDate(tour.getDepartureDate());
        tourRepository.save(existing);
        return "redirect:/tours";
    }


    @GetMapping("/tours/delete/{id}")
    public String deleteTour(@PathVariable Long id) {
        tourRepository.deleteById(id);
        return "redirect:/tours";
    }
}