package com.parkinglot.domain.parking;

import com.parkinglot.domain.vehicle.VehicleType;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class ParkingFloor {

    private final int floorNumber;
    private final int numberOfEntranceTerminals;
    private final int numberOfExitTerminals;
    private final Map<VehicleType, List<ParkingSlot>> parkingSlotsByVehicleType;

    public ParkingFloor(ParkingFloorBuilder builder){
        this.floorNumber = builder.floorNumber;
        this.numberOfEntranceTerminals = builder.numberOfEntranceTerminals;
        this.numberOfExitTerminals = builder.numberOfExitTerminals;
        this.parkingSlotsByVehicleType = builder.parkingSlotsByVehicleType;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public int getNumberOfEntranceTerminals() {
        return numberOfEntranceTerminals;
    }

    public int getNumberOfExitTerminals() {
        return numberOfExitTerminals;
    }

    public Map<VehicleType, List<ParkingSlot>> getParkingSlotsByVehicleType() {
        return Collections.unmodifiableMap(parkingSlotsByVehicleType);
    }

    public static ParkingFloorBuilder getBuilder(int floorNumber) {
        return new ParkingFloorBuilder(floorNumber);
    }

    public static class ParkingFloorBuilder {
        private final int floorNumber;
        private int numberOfEntranceTerminals;
        private int numberOfExitTerminals;
        private Map<VehicleType, List<ParkingSlot>> parkingSlotsByVehicleType;

        public ParkingFloorBuilder(int floorNumber) {
            this.floorNumber = floorNumber;
        }

        public ParkingFloorBuilder numberOfEntranceTerminals(int numberOfEntranceTerminals) {
            this.numberOfEntranceTerminals = numberOfEntranceTerminals;
            return this;
        }

        public ParkingFloorBuilder numberOfExitTerminals(int numberOfExitTerminals) {
            this.numberOfExitTerminals = numberOfExitTerminals;
            return this;
        }

        public ParkingFloorBuilder parkingSlotsByVehicleType(Map<VehicleType, List<ParkingSlot>> parkingSlotsByVehicleType) {
            this.parkingSlotsByVehicleType = parkingSlotsByVehicleType;
            return this;
        }

        public ParkingFloor build() {
            return new ParkingFloor(this);
        }
    }
}
