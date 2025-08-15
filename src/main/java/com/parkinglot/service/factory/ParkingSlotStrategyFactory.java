package com.parkinglot.service.factory;

import com.parkinglot.domain.parking.ParkingFloor;
import com.parkinglot.domain.parking.ParkingSlotStrategyType;
import com.parkinglot.service.slotstrategy.NearestSlotStrategy;
import com.parkinglot.service.slotstrategy.ParkingSlotStrategy;

import java.util.Map;

public class ParkingSlotStrategyFactory {

    public static ParkingSlotStrategy getStrategy(
            ParkingSlotStrategyType parkingSlotStrategyType,
            Map<Integer, ParkingFloor> parkingFloors) {
        if (parkingSlotStrategyType == null) {
            throw new IllegalArgumentException("Parking slot strategy type cannot be null");
        }

        if (parkingSlotStrategyType == ParkingSlotStrategyType.NEAREST) {
            return NearestSlotStrategy.getInstance(parkingFloors);
        }

        throw new IllegalArgumentException("Unsupported parking slot strategy type: " + parkingSlotStrategyType);
    }
}
