package com.example.travel;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Booking {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    
    public String passengerName;
    public String passportNumber;
    public LocalDateTime bookingDate = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "flight_id")
    public Flight flight;

    public Booking() {}
}