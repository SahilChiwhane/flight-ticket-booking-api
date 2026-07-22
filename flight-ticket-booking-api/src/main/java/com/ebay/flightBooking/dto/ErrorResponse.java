package com.ebay.flightBooking.dto;

import java.time.Instant;
import java.util.Map;

/**
 * Uniform error body returned by GlobalExceptionHandler.
 * {@code fieldErrors} is populated only for validation failures (400s
 * from @Valid); it's null otherwise so the JSON stays clean for
 * 404/409 responses.
 */
public class ErrorResponse {

    private final Instant timestamp;
    private final int status;
    private final String error;
    private final String message;
    private final Map<String, String> fieldErrors;

    public ErrorResponse(int status, String error, String message, Map<String, String> fieldErrors) {
        this.timestamp = Instant.now();
        this.status = status;
        this.error = error;
        this.message = message;
        this.fieldErrors = fieldErrors;
    }

    public ErrorResponse(int status, String error, String message) {
        this(status, error, message, null);
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public Map<String, String> getFieldErrors() {
        return fieldErrors;
    }
}
