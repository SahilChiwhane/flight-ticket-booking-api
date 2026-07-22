package com.ebay.flightBooking.service;

import com.ebay.flightBooking.dto.BookingRequest;
import com.ebay.flightBooking.exception.FlightNotFoundException;
import com.ebay.flightBooking.model.Booking;
import com.ebay.flightBooking.model.Flight;
import com.ebay.flightBooking.repository.BookingRepository;
import com.ebay.flightBooking.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Collection;
import java.util.UUID;

/**
 * Orchestrates booking creation:
 *   1. Validate the flight exists.
 *   2. Atomically reserve seats via FlightRepository (this is where
 *      overbooking is actually prevented — see FlightRepository.reserveSeats).
 *   3. Persist and return the resulting Booking.
 *
 * Note on step 1 vs step 2: the existence check here is for a clean, fast-failing
 * flow and a clear error message. The real source of truth for both "does this
 * flight exist" and "are there enough seats" is still the atomic compute() inside
 * reserveSeats() — a flight could theoretically be removed between steps 1 and 2
 * in a more complex system, so reserveSeats() re-validates and throws
 * FlightNotFoundException/SeatUnavailableException itself rather than trusting
 * this pre-check alone.
 */
@Service
public class BookingService {

    private final FlightRepository flightRepository;
    private final BookingRepository bookingRepository;

    public BookingService(FlightRepository flightRepository, BookingRepository bookingRepository) {
        this.flightRepository = flightRepository;
        this.bookingRepository = bookingRepository;
    }

    public Collection<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public Flight getFlightDetails(String flightNumber) {
        return flightRepository.findByFlightNumber(flightNumber)
                .orElseThrow(() -> new FlightNotFoundException(flightNumber));
    }

    public Booking createBooking(BookingRequest request) {
        // Step 1: validate flight existence up front for a clear error path.
        flightRepository.findByFlightNumber(request.getFlightNumber())
                .orElseThrow(() -> new FlightNotFoundException(request.getFlightNumber()));

        // Step 2: atomically check-and-decrement available seats.
        // Throws SeatUnavailableException if not enough seats remain.
        flightRepository.reserveSeats(request.getFlightNumber(), request.getSeatCount());

        // Step 3: build and persist the booking record.
        Booking booking = new Booking(
                UUID.randomUUID().toString(),
                request.getFlightNumber(),
                request.getPassengerName(),
                request.getSeatCount(),
                Instant.now()
        );

        return bookingRepository.save(booking);
    }
}
