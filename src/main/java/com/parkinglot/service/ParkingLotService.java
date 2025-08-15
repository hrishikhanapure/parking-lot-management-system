package com.parkinglot.service;

import com.parkinglot.domain.parking.ParkingTicket;
import com.parkinglot.service.terminal.Terminal;
import com.parkinglot.domain.vehicle.Vehicle;

import java.time.Instant;

public interface ParkingLotService {
    public ParkingTicket parkVehicle(Terminal entranceTerminal, Vehicle vehicle);
    public ParkingTicket getParkingTicket(String ticketNumber);
    public ParkingTicket unparkVehicle(ParkingTicket parkingTicket, Instant exitTime);
}
