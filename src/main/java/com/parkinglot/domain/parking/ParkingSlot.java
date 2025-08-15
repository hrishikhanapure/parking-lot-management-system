package com.parkinglot.domain.parking;

import com.parkinglot.domain.vehicle.Vehicle;
import com.parkinglot.domain.vehicle.VehicleType;
import java.util.Objects;

/**
 * Represents a parking slot in the parking lot system.
 * Each slot has a unique number, supports specific vehicle types, and tracks occupancy.
 */
public class ParkingSlot implements Comparable<ParkingSlot> {

    private final String slotNumber;
    private final VehicleType supportedVehicleType;
    private final int floorNumber;
    private Vehicle occupyingVehicle;
    private boolean isAvailable;
    private int priority;

    /**
     * Constructor for ParkingSlot.
     *
     * @param slotNumber unique identifier for the slot
     * @param supportedVehicleType the type of vehicle this slot can accommodate
     * @param floorNumber the floor number where this slot is located
     * @param priority the priority of the slot - lower numbers indicate higher priority
     * @throws IllegalArgumentException if slotNumber is null/empty or floorNumber is negative
     */
    public ParkingSlot(String slotNumber, VehicleType supportedVehicleType, int floorNumber, int priority) {
        if (slotNumber == null || slotNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Slot number cannot be null or empty");
        }
        if (floorNumber < 0) {
            throw new IllegalArgumentException("Floor number cannot be negative");
        }

        if(priority < 0) {
            throw new IllegalArgumentException("Priority cannot be negative");
        }

        this.slotNumber = slotNumber.trim().toUpperCase();
        this.supportedVehicleType = supportedVehicleType;
        this.floorNumber = floorNumber;
        this.occupyingVehicle = null;
        this.isAvailable = true;
    }

    /**
     * Parks a vehicle in this slot.
     *
     * @param vehicle the vehicle to park
     * @throws IllegalStateException if slot is already occupied
     * @throws IllegalArgumentException if vehicle is null or vehicle type is not compatible
     */
    public void parkVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }
        if (!isAvailable) {
            throw new IllegalStateException("Parking slot " + slotNumber + " is already occupied");
        }
        if (!vehicle.getVehicleType().canFitInSpot(supportedVehicleType)) {
            throw new IllegalArgumentException("Vehicle type " + vehicle.getVehicleType() +
                                             " cannot fit in slot designed for " + supportedVehicleType);
        }

        this.occupyingVehicle = vehicle;
        this.isAvailable = false;
    }

    /**
     * Removes the vehicle from this slot.
     *
     * @throws IllegalStateException if slot is already empty
     */
    public void removeVehicle() {
        if (isAvailable) {
            throw new IllegalStateException("Parking slot " + slotNumber + " is already empty");
        }

        this.occupyingVehicle = null;
        this.isAvailable = true;
    }

    // Getters
    public String getSlotNumber() {
        return slotNumber;
    }

    public VehicleType getSupportedVehicleType() {
        return supportedVehicleType;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public Vehicle getOccupyingVehicle() {
        return occupyingVehicle;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public int getPriority() {
        return priority;
    }

    /**
     * Checks if this slot can accommodate the given vehicle type.
     *
     * @param vehicleType the vehicle type to check
     * @return true if the vehicle can fit in this slot
     */
    public boolean canAccommodate(VehicleType vehicleType) {
        return vehicleType.canFitInSpot(supportedVehicleType);
    }

    @Override
    public int compareTo(ParkingSlot other) {
        // Order by priority (lower number = higher priority)
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ParkingSlot that = (ParkingSlot) obj;
        return Objects.equals(slotNumber, that.slotNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(slotNumber);
    }

    @Override
    public String toString() {
        return String.format("ParkingSlot{slotNumber='%s', floor=%d, type=%s, available=%s, vehicle=%s}",
                           slotNumber, floorNumber, priority, supportedVehicleType, isAvailable,
                           occupyingVehicle != null ? occupyingVehicle.getVehicleNumber() : "none");
    }
}
