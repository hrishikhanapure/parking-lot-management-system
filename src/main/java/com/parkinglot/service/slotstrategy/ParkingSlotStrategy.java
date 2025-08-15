package com.parkinglot.service.slotstrategy;

import com.parkinglot.domain.parking.ParkingSlot;
import com.parkinglot.service.terminal.Terminal;
import com.parkinglot.domain.vehicle.VehicleType;

import java.util.Optional;

public interface ParkingSlotStrategy {

    public Optional<ParkingSlot> getParkingSlot(Terminal entranceTerminal, VehicleType vehicleType);

    public void releaseParkingSlot(Terminal exitTerminal, ParkingSlot parkingSlot);
}
