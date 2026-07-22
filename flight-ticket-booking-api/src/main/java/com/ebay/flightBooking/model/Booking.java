package com.ebay.flightBooking.model;

import java.time.Instant;

/**
 * Domain model representing a confirmed booking.
 *
 * Modeled as an immutable record: once a booking is created it should
 * never be mutated in place — cancellations/changes are handled by
 * creating a new state (or a separate status field) at the service layer,
 * not by editing this object.
 */
public record Booking(
        String bookingId,
        String flightNumber,
        String passengerName,
        int seatCount,
        Instant bookedAt
) {
}
