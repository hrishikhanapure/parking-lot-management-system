package com.parkinglot.service.factory;

import com.parkinglot.domain.parking.ParkingLot;
import com.parkinglot.service.ParkingLotService;
import com.parkinglot.service.ParkingLotServiceImpl;
import com.parkinglot.service.pricecalculator.PriceCalculationService;
import com.parkinglot.service.pricecalculator.PriceCalculationServiceImpl;
import com.parkinglot.service.slotstrategy.ParkingSlotStrategy;

public class ParkingLotFactory {

    public static ParkingLotService createParkingLot(ParkingLot parkingLot) {
        ParkingSlotStrategy parkingSlotStrategy = ParkingSlotStrategyFactory.getStrategy(
                parkingLot.getParkingSlotStrategyType(), parkingLot.getParkingFloors());

        PriceCalculationService priceCalculationService =
                new PriceCalculationServiceImpl(parkingLot.getPricePerHour());

        return new ParkingLotServiceImpl(parkingLot, parkingSlotStrategy, priceCalculationService);
    }
}
