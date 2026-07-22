package com.ebay.flightBooking.repository;

import com.ebay.flightBooking.exception.FlightNotFoundException;
import com.ebay.flightBooking.exception.SeatUnavailableException;
import com.ebay.flightBooking.model.Flight;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory repository for {@link Flight} inventory.
 *
 * Concurrency strategy:
 * {@link ConcurrentHashMap#compute(Object, java.util.function.BiFunction)} is used
 * for seat reservation/release. compute() guarantees that the remapping function
 * runs atomically for a given key (the JDK internally synchronizes on the bin for
 * that key), so the "check available seats, then decrement" sequence can never
 * interleave across two threads booking the same flight. This gives us
 * check-then-act atomicity without hand-rolled locks, and — because each flight's
 * key is locked independently — bookings on different flights never contend with
 * each other.
 */
@Repository
public class FlightRepository {

    private final ConcurrentHashMap<String, Flight> flights = new ConcurrentHashMap<>();

    @PostConstruct
    public void seedData() {
        flights.put("FL-101", new Flight("FL-101", "BLR", "DEL", 180, 180));
        flights.put("FL-102", new Flight("FL-102", "BOM", "BLR", 150, 150));
        flights.put("FL-103", new Flight("FL-103", "DEL", "HYD", 200, 45));
    }

    public Optional<Flight> findByFlightNumber(String flightNumber) {
        return Optional.ofNullable(flights.get(flightNumber));
    }

    public Collection<Flight> findAll() {
        return flights.values();
    }

    public Flight save(Flight flight) {
        flights.put(flight.getFlightNumber(), flight);
        return flight;
    }

    /**
     * Atomically reserves {@code seatCount} seats on the given flight, preventing
     * overbooking under concurrent requests. Throws if the flight doesn't exist
     * or doesn't have enough seats left.
     *
     * @return the updated Flight after the reservation
     */
    public Flight reserveSeats(String flightNumber, int seatCount) {
        Flight[] holder = new Flight[1];

        flights.compute(flightNumber, (key, existing) -> {
            if (existing == null) {
                throw new FlightNotFoundException(flightNumber);
            }
            if (existing.getAvailableSeats() < seatCount) {
                throw new SeatUnavailableException(flightNumber, seatCount, existing.getAvailableSeats());
            }
            existing.setAvailableSeats(existing.getAvailableSeats() - seatCount);
            holder[0] = existing;
            return existing;
        });

        return holder[0];
    }

    /**
     * Atomically releases {@code seatCount} seats back to the flight's inventory
     * (e.g. on booking cancellation). Never exceeds totalSeats.
     */
    public Flight releaseSeats(String flightNumber, int seatCount) {
        Flight[] holder = new Flight[1];

        flights.compute(flightNumber, (key, existing) -> {
            if (existing == null) {
                throw new FlightNotFoundException(flightNumber);
            }
            int restored = Math.min(existing.getTotalSeats(), existing.getAvailableSeats() + seatCount);
            existing.setAvailableSeats(restored);
            holder[0] = existing;
            return existing;
        });

        return holder[0];
    }
}
