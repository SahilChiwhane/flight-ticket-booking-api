package com.ebay.flightBooking.exception;

public class SeatUnavailableException extends RuntimeException {

    public SeatUnavailableException(String flightNumber, int requested, int available) {
        super("Cannot reserve " + requested + " seat(s) on flight " + flightNumber
                + " — only " + available + " available");
    }
}
