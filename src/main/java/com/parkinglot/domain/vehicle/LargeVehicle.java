package com.parkinglot.domain.vehicle;

/**
 * Represents a large vehicle in the parking lot system.
 * Large vehicles include trucks, buses, RVs, and other oversized vehicles
 * that require larger parking spaces.
 */
public class LargeVehicle extends Vehicle {

    /**
     * Constructor for LargeVehicle.
     * 
     * @param vehicleNumber the unique identifier for the large vehicle
     * @throws IllegalArgumentException if vehicleNumber is null, empty, or blank
     */
    public LargeVehicle(String vehicleNumber) {
        super(vehicleNumber);
    }

    /**
     * Returns the vehicle type for large vehicles.
     * 
     * @return VehicleType.LARGE
     */
    @Override
    public VehicleType getVehicleType() {
        return VehicleType.LARGE;
    }
}
