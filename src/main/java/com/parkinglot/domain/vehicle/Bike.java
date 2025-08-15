package com.parkinglot.domain.vehicle;

/**
 * Represents a bike vehicle in the parking lot system.
 * Bikes are two-wheeler vehicles that require minimal parking space.
 */
public class Bike extends Vehicle {

    /**
     * Constructor for Bike.
     *
     * @param vehicleNumber the unique identifier for the bike
     * @throws IllegalArgumentException if vehicleNumber is null, empty, or blank
     */
    public Bike(String vehicleNumber) {
        super(vehicleNumber);
    }

    /**
     * Returns the vehicle type for bikes.
     *
     * @return VehicleType.BIKE
     */
    @Override
    public VehicleType getVehicleType() {
        return VehicleType.BIKE;
    }
}
