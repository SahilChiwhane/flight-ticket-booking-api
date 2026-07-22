package com.ebay.flightBooking.repository;

import com.ebay.flightBooking.model.Booking;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory store for created bookings, keyed by bookingId.
 * Not explicitly required by the spec, but included since a Booking model
 * needs somewhere to live once FlightRepository.reserveSeats() succeeds —
 * wire this into your BookingService alongside FlightRepository.
 */
@Repository
public class BookingRepository {

    private final ConcurrentHashMap<String, Booking> bookings = new ConcurrentHashMap<>();

    public Booking save(Booking booking) {
        bookings.put(booking.bookingId(), booking);
        return booking;
    }

    public Optional<Booking> findById(String bookingId) {
        return Optional.ofNullable(bookings.get(bookingId));
    }

    public Collection<Booking> findAll() {
        return bookings.values();
    }
}
