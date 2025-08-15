package com.parkinglot.service.terminal;

import com.parkinglot.domain.parking.ParkingTicket;
import com.parkinglot.domain.vehicle.Vehicle;

public interface VehicleEntryCapable {
    public ParkingTicket parkVehicle(Vehicle vehicle);
}

