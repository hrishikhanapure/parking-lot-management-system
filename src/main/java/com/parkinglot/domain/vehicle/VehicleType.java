package com.parkinglot.domain.vehicle;

/**
 * Enumeration representing different types of vehicles in the parking lot system.
 * Each vehicle type has specific characteristics and parking requirements.
 */
public enum VehicleType {
    
    /**
     * Two-wheeler vehicles like motorcycles, scooters, bicycles.
     * Requires minimal parking space.
     */
    BIKE("Bike", 1),
    
    /**
     * Four-wheeler passenger vehicles.
     * Requires standard parking space.
     */
    CAR("Car", 2),
    
    /**
     * Large vehicles like trucks, buses, RVs.
     * Requires larger parking space.
     */
    LARGE("Large Vehicle", 3);

    private final String displayName;
    private final int parkingSpaceRequirement;

    /**
     * Constructor for VehicleType enum.
     * 
     * @param displayName human-readable name for the vehicle type
     * @param parkingSpaceRequirement relative space requirement (1=small, 2=medium, 3=large)
     */
    VehicleType(String displayName, int parkingSpaceRequirement) {
        this.displayName = displayName;
        this.parkingSpaceRequirement = parkingSpaceRequirement;
    }

    /**
     * Gets the human-readable display name for this vehicle type.
     * 
     * @return the display name
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Gets the parking space requirement for this vehicle type.
     * Higher numbers indicate larger space requirements.
     * 
     * @return the parking space requirement level
     */
    public int getParkingSpaceRequirement() {
        return parkingSpaceRequirement;
    }

    /**
     * Determines if this vehicle type can fit in a parking spot designed for another type.
     * 
     * @param spotType the vehicle type the parking spot is designed for
     * @return true if this vehicle can fit in the spot, false otherwise
     */
    public boolean canFitInSpot(VehicleType spotType) {
        return this.parkingSpaceRequirement <= spotType.parkingSpaceRequirement;
    }
}
