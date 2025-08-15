package com.parkinglot.exception;

// Create a custom exception class
public class ParkingSlotUnavailableException extends RuntimeException {
    public ParkingSlotUnavailableException(String message) {
        super(message);
    }
}
