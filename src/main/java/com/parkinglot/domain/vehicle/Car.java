package com.parkinglot.domain.vehicle;

/**
 * Represents a car vehicle in the parking lot system.
 * Cars are four-wheeler passenger vehicles that require standard parking spaces.
 */
public class Car extends Vehicle {

    /**
     * Constructor for Car.
     *
     * @param vehicleNumber the unique identifier for the car
     * @throws IllegalArgumentException if vehicleNumber is null, empty, or blank
     */
    public Car(String vehicleNumber) {
        super(vehicleNumber);
    }

    /**
     * Returns the vehicle type for cars.
     *
     * @return VehicleType.CAR
     */
    @Override
    public VehicleType getVehicleType() {
        return VehicleType.CAR;
    }
}
