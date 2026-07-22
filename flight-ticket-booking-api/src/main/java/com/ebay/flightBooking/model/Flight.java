package com.ebay.flightBooking.model;

import java.util.Objects;

/**
 * Domain model representing a flight and its seat inventory.
 *
 * Mutable by design: {@code availableSeats} changes as bookings are made
 * or cancelled. Callers must NOT mutate seat counts directly from outside
 * the repository layer — {@link com.ebay.flightBooking.repository.FlightRepository}
 * owns the synchronization needed to keep updates thread-safe and prevent
 * overbooking. Treat the setters here as repository-internal.
 */
public class Flight {

    private final String flightNumber;
    private final String origin;
    private final String destination;
    private final int totalSeats;
    private int availableSeats;

    public Flight(String flightNumber, String origin, String destination,
                  int totalSeats, int availableSeats) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    /**
     * Package-private/repository-only mutator. Not synchronized here — the
     * caller (FlightRepository) is responsible for synchronizing on this
     * Flight instance before invoking this method.
     */
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Flight flight)) return false;
        return Objects.equals(flightNumber, flight.flightNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(flightNumber);
    }

    @Override
    public String toString() {
        return "Flight{" +
                "flightNumber='" + flightNumber + '\'' +
                ", origin='" + origin + '\'' +
                ", destination='" + destination + '\'' +
                ", totalSeats=" + totalSeats +
                ", availableSeats=" + availableSeats +
                '}';
    }
}
