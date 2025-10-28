package com.example.tour.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;


@Entity
@Table(name = "tours")
public class Tour {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "Пункт назначения не может быть пустым")
    @Size(min = 2, max = 100, message = "Название должно содержать от 2 до 100 символов")
    private String destination;


    @NotNull(message = "Цена обязательна")
    @DecimalMin(value = "0.0", inclusive = false, message = "Цена должна быть больше 0")
    private Double price;


    @NotNull(message = "Дата вылета обязательна")
    @Future(message = "Дата вылета должна быть в будущем")
    @Column(name = "departure_date")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate departureDate;


    public Tour() {}


    // геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }


    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }


    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }


    public LocalDate getDepartureDate() { return departureDate; }
    public void setDepartureDate(LocalDate departureDate) { this.departureDate = departureDate; }
}