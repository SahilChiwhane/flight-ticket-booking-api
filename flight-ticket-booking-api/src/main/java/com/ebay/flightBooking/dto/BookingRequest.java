package com.ebay.flightBooking.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/**
 * Inbound request payload for creating a booking.
 * Validated at the controller layer via {@code @Valid}.
 */
public class BookingRequest {

    @NotBlank(message = "flightNumber must not be blank")
    private String flightNumber;

    @NotBlank(message = "passengerName must not be blank")
    private String passengerName;

    @Min(value = 1, message = "seatCount must be at least 1")
    private int seatCount;

    public BookingRequest() {
    }

    public BookingRequest(String flightNumber, String passengerName, int seatCount) {
        this.flightNumber = flightNumber;
        this.passengerName = passengerName;
        this.seatCount = seatCount;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public int getSeatCount() {
        return seatCount;
    }

    public void setSeatCount(int seatCount) {
        this.seatCount = seatCount;
    }
}
