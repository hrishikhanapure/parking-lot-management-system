package com.parkinglot.service.pricecalculator;

import com.parkinglot.domain.parking.ParkingTicket;
import com.parkinglot.domain.vehicle.VehicleType;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public class PriceCalculationServiceImpl implements PriceCalculationService{

    private final Map<VehicleType, List<Double>> pricePerHour;

    public PriceCalculationServiceImpl(Map<VehicleType, List<Double>> pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    @Override
    public double calculatePrice(ParkingTicket parkingTicket, Instant exitTime) {
        double finalPrice = 0.0;

        if (parkingTicket == null) {
            throw new IllegalArgumentException("ParkingTicket can not be null");
        }

        if(exitTime == null) {
            throw new IllegalArgumentException("Exit time can not be null");
        }

        if(exitTime.isBefore(parkingTicket.entryTime())) {
            throw new IllegalArgumentException("Exit time can not be before entry time");
        }

        double parkingDuration = parkingTicket.getParkingHoursDecimal(exitTime);
        VehicleType vehicleType = parkingTicket.parkingSlot().getSupportedVehicleType();
        List<Double> priceList = pricePerHour.get(vehicleType);

        if(priceList == null || priceList.isEmpty()) {
            throw new IllegalArgumentException("Price per hour not found for vehicle type " + vehicleType);
        }

        int index = 0;
        // Process each hour
        while(parkingDuration > 0) {
            if(parkingDuration <= 1.0) {
                // Partial hour
                finalPrice += priceList.get(index) * parkingDuration;
                parkingDuration = 0;
            } else {
                // Full hour
                finalPrice += priceList.get(index);
                parkingDuration -= 1.0;
            }

            // Move to next rate if available, otherwise stay at current rate
            if(index < priceList.size() - 1) {
                index++;
            }
        }


        return finalPrice;
    }
}
