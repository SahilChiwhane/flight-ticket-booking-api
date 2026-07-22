package com.ebay.flightBooking.controller;

import com.ebay.flightBooking.dto.BookingRequest;
import com.ebay.flightBooking.model.Booking;
import com.ebay.flightBooking.model.Flight;
import com.ebay.flightBooking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api/v1")
public class FlightBookingController {

    private final BookingService bookingService;

    public FlightBookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/flights")
    public ResponseEntity<Collection<Flight>> getAllFlights() {
        return ResponseEntity.ok(bookingService.getAllFlights());
    }

    @GetMapping("/flights/{flightNumber}")
    public ResponseEntity<Flight> getFlight(@PathVariable String flightNumber) {
        return ResponseEntity.ok(bookingService.getFlightDetails(flightNumber));
    }

    @PostMapping("/bookings")
    public ResponseEntity<Booking> createBooking(@Valid @RequestBody BookingRequest request) {
        Booking booking = bookingService.createBooking(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(booking);
    }
}
