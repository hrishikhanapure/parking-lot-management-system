package com.parkinglot.service.slotstrategy;

import com.parkinglot.domain.parking.ParkingFloor;
import com.parkinglot.domain.parking.ParkingSlot;
import com.parkinglot.service.terminal.Terminal;
import com.parkinglot.domain.vehicle.VehicleType;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.PriorityBlockingQueue;

/**
 * Implementation of ParkingSlotStrategy that finds the nearest available slot
 * to the entrance terminal on the same floor.
 */
public class NearestSlotStrategy implements ParkingSlotStrategy {
    private Map<Integer, Map<VehicleType, PriorityBlockingQueue<ParkingSlot>>> availableSlots;

    private NearestSlotStrategy(
            Map<Integer, Map<VehicleType, PriorityBlockingQueue<ParkingSlot>>> availableSlots){
        this.availableSlots = availableSlots;
    }

    /**
     * Finds the nearest available parking slot for the given vehicle type on the specified floor.
     *
     * @param entranceTerminal the terminal where the vehicle is entering
     * @param vehicleType the type of vehicle that needs a parking slot
     * @return Optional containing the nearest available slot, or empty if no slots are available
     * @throws IllegalArgumentException if entranceTerminal or vehicleType is null,
     *                                  or if the floor/vehicle type is not supported
     */
    @Override
    public Optional<ParkingSlot> getParkingSlot(Terminal entranceTerminal, VehicleType vehicleType) {
        if (entranceTerminal == null) {
            throw new IllegalArgumentException("Entrance terminal cannot be null");
        }
        if (vehicleType == null) {
            throw new IllegalArgumentException("Vehicle type cannot be null");
        }

        int floorNumber = entranceTerminal.getFloorNumber();
        Map<VehicleType, PriorityBlockingQueue<ParkingSlot>> floorSlots = availableSlots.get(floorNumber);

        if (floorSlots == null) {
            throw new IllegalArgumentException("Floor " + floorNumber + " does not exist in parking lot");
        }

        PriorityBlockingQueue<ParkingSlot> typeSlots = floorSlots.get(vehicleType);
        if (typeSlots == null) {
            throw new IllegalArgumentException("Vehicle type " + vehicleType + " is not supported on floor " + floorNumber);
        }

        if (typeSlots.isEmpty()) {
            return Optional.empty();
        }

        ParkingSlot selectedSlot = typeSlots.poll();
        return Optional.ofNullable(selectedSlot);
    }

    /**
     * Releases a parking slot when a vehicle exits, making it available for future use.
     * The slot is automatically added back to the priority queue for its floor and vehicle type.
     *
     * @param exitTerminal the terminal where the vehicle is exiting
     * @param parkingSlot the parking slot to be released
     * @throws IllegalArgumentException if exitTerminal or parkingSlot is null,
     *                                  or if the floor/vehicle type is not supported
     */
    @Override
    public void releaseParkingSlot(Terminal exitTerminal, ParkingSlot parkingSlot) {
        if (exitTerminal == null) {
            throw new IllegalArgumentException("Exit terminal cannot be null");
        }
        if (parkingSlot == null) {
            throw new IllegalArgumentException("Parking slot cannot be null");
        }

        int floorNumber = exitTerminal.getFloorNumber();
        VehicleType vehicleType = parkingSlot.getSupportedVehicleType();

        Map<VehicleType, PriorityBlockingQueue<ParkingSlot>> floorSlots = availableSlots.get(floorNumber);
        if (floorSlots == null) {
            throw new IllegalArgumentException("Floor " + floorNumber + " does not exist in parking lot");
        }

        PriorityBlockingQueue<ParkingSlot> typeSlots = floorSlots.get(vehicleType);
        if (typeSlots == null) {
            throw new IllegalArgumentException("Vehicle type " + vehicleType + " is not supported on floor " + floorNumber);
        }

        // Mark the slot as available and add it back to the queue
        parkingSlot.removeVehicle();
        typeSlots.add(parkingSlot);
    }

    /**
     * Factory method to create a NearestSlotStrategy instance initialized with parking floors.
     *
     * @param parkingFloors map of floor numbers to parking floors
     * @return a new NearestSlotStrategy instance with all available slots organized by floor and vehicle type
     * @throws IllegalArgumentException if parkingFloors is null
     */
    public static NearestSlotStrategy getInstance(Map<Integer, ParkingFloor> parkingFloors) {
        if (parkingFloors == null) {
            throw new IllegalArgumentException("Parking floors map cannot be null");
        }
        Map<Integer, Map<VehicleType, PriorityBlockingQueue<ParkingSlot>>> availableSlots = new HashMap<>();

        parkingFloors.forEach((floorNumber, parkingFloor) -> {
            parkingFloor.getParkingSlotsByVehicleType().forEach((vehicleType, parkingSlots) -> {
                availableSlots.computeIfAbsent(floorNumber, k -> new HashMap<>())
                        .computeIfAbsent(vehicleType, k -> new PriorityBlockingQueue<>())
                        .addAll(parkingSlots);
            });
        });

        return new NearestSlotStrategy(availableSlots);
    }
}
