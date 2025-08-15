package com.parkinglot.domain.vehicle;

import java.util.Objects;

/**
 * Abstract base class representing a vehicle in the parking lot system.
 * All vehicles must have a unique vehicle number and a specific type.
 */
public abstract class Vehicle {

    private final String vehicleNumber;

    /**
     * Constructor for Vehicle.
     *
     * @param vehicleNumber the unique identifier for the vehicle
     * @throws IllegalArgumentException if vehicleNumber is null, empty, or blank
     */
    public Vehicle(String vehicleNumber) {
        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle number cannot be null or empty");
        }
        this.vehicleNumber = vehicleNumber.trim().toUpperCase();
    }

    /**
     * Gets the vehicle number.
     *
     * @return the vehicle number
     */
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    /**
     * Abstract method to get the vehicle type.
     * Must be implemented by all concrete vehicle classes.
     *
     * @return the type of this vehicle
     */
    public abstract VehicleType getVehicleType();

    /**
     * Gets the display name for this vehicle type.
     *
     * @return a human-readable name for the vehicle type
     */
    public String getVehicleTypeName() {
        return getVehicleType().getDisplayName();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicle vehicle = (Vehicle) obj;
        return Objects.equals(vehicleNumber, vehicle.vehicleNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicleNumber);
    }

    @Override
    public String toString() {
        return String.format("%s{vehicleNumber='%s', type=%s}",
                           getClass().getSimpleName(),
                           vehicleNumber,
                           getVehicleType());
    }
}

