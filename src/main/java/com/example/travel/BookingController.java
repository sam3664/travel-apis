package com.example.travel;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/travel")
public class BookingController {

    private final FlightRepository flightRepo;
    private final BookingRepository bookingRepo;

    public BookingController(FlightRepository flightRepo, BookingRepository bookingRepo) {
        this.flightRepo = flightRepo;
        this.bookingRepo = bookingRepo;
    }

    // POST: Create a new Flight
    @PostMapping("/flights")
    public Flight addFlight(@RequestBody Flight flight) {
        return flightRepo.save(flight);
    }

    // GET: List all Flights
    @GetMapping("/flights")
    public List<Flight> getAllFlights() {
        return flightRepo.findAll();
    }

    // POST: Create a Booking
    @PostMapping("/bookings")
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingRepo.save(booking);
    }

    // GET: List all Bookings
    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }
}