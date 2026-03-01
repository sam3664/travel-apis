package com.example.travel;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class Flight {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    
    public String flightNumber;
    public String origin;
    public String destination;
    public BigDecimal price;

    // Default constructor for JPA
    public Flight() {}

    public Flight(String flightNumber, String origin, String destination, BigDecimal price) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.price = price;
    }
}