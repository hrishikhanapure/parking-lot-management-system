package com.parkinglot.service.terminal;

import com.parkinglot.domain.parking.ParkingTicket;

import java.time.Instant;

public interface VehicleExitCapable {
    public ParkingTicket unparkVehicle(String ticketNumber, Instant exitTime);
}
