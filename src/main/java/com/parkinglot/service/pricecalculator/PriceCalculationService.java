package com.parkinglot.service.pricecalculator;

import com.parkinglot.domain.parking.ParkingTicket;

import java.time.Instant;

public interface PriceCalculationService {

    double calculatePrice(ParkingTicket parkingTicket, Instant exitTime);
}
