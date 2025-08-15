package com.parkinglot.domain.parking;

import com.parkinglot.service.factory.ParkingLotFactory;
import com.parkinglot.service.ParkingLotService;
import com.parkinglot.domain.vehicle.VehicleType;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class ParkingLot {
    private final String parkingLotName;
    private final int numberOfFloors;
    private final Map<Integer, ParkingFloor> parkingFloors;
    private final ParkingSlotStrategyType parkingSlotStrategyType;
    private final Map<VehicleType, List<Double>> pricePerHour;

    public ParkingLot(ParkingLotBuilder builder) {
        this.parkingLotName = builder.parkingLotName;
        this.numberOfFloors = builder.numberOfFloors;
        this.parkingFloors = Collections.unmodifiableMap(builder.parkingFloors);
        this.parkingSlotStrategyType = builder.parkingSlotStrategyType;
        this.pricePerHour = Collections.unmodifiableMap(builder.pricePerHour);
    }

    public String getParkingLotName() {
        return parkingLotName;
    }
    public int getNumberOfFloors() {
        return numberOfFloors;
    }
    public Map<Integer, ParkingFloor> getParkingFloors() {
        return parkingFloors;
    }
    public Map<VehicleType, List<Double>> getPricePerHour() {
        return pricePerHour;
    }
    public ParkingSlotStrategyType getParkingSlotStrategyType() {
        return parkingSlotStrategyType;
    }

    public static ParkingLotBuilder getBuilder(String parkingLotName) {
        return new ParkingLotBuilder(parkingLotName);
    }

    public static class ParkingLotBuilder {
        private final String parkingLotName;
        private int numberOfFloors;
        private Map<Integer, ParkingFloor> parkingFloors;
        private ParkingSlotStrategyType parkingSlotStrategyType;
        private Map<VehicleType, List<Double>> pricePerHour;

        public ParkingLotBuilder(String parkingLotName) {
            if (parkingLotName == null || parkingLotName.trim().isEmpty()) {
                throw new IllegalArgumentException("Parking lot name cannot be null or empty");
            }

            this.parkingLotName = parkingLotName;
        }

        public ParkingLotBuilder setNumberOfFloors(int numberOfFloors) {
            if(numberOfFloors < 0) {
                throw new IllegalArgumentException("Number of floors cannot be negative");
            }

            this.numberOfFloors = numberOfFloors;
            return this;
        }

        public ParkingLotBuilder setParkingFloors(Map<Integer, ParkingFloor> parkingFloors) {
            if(parkingFloors == null) {
                throw new IllegalArgumentException("Parking floors cannot be null");
            }
            if(parkingFloors.isEmpty()) {
                throw new IllegalArgumentException("Parking floors cannot be empty");
            }

            if(parkingFloors.size() != numberOfFloors) {
                throw new IllegalArgumentException("Number of parking floors does not match");
            }

            this.parkingFloors = parkingFloors;
            return this;
        }

        public ParkingLotBuilder setPricePerHour(Map<VehicleType, List<Double>> pricePerHour) {
            if(pricePerHour == null) {
                throw new IllegalArgumentException("Price per hour cannot be null");
            }

            if(pricePerHour.isEmpty()) {
                throw new IllegalArgumentException("Price per hour cannot be empty");
            }

            this.pricePerHour = pricePerHour;
            return this;
        }

        public ParkingLotBuilder setParkingSlotStrategy(ParkingSlotStrategyType parkingSlotStrategyType) {
            if(parkingSlotStrategyType == null) {
                throw new IllegalArgumentException("Parking slot strategy type cannot be null");
            }

            this.parkingSlotStrategyType = parkingSlotStrategyType;
            return this;
        }

        public ParkingLotService build() {
            ParkingLot parkingLot = new ParkingLot(this);
            return ParkingLotFactory.createParkingLot(parkingLot);
        }
    }
}
