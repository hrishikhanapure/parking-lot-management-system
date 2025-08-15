package com.parkinglot.service.terminal;

import com.parkinglot.domain.parking.ParkingTicket;
import com.parkinglot.domain.parking.TerminalType;
import com.parkinglot.domain.vehicle.Vehicle;
import com.parkinglot.exception.ParkingSlotUnavailableException;
import com.parkinglot.service.ParkingLotService;

/**
 * Represents an entrance terminal in the parking lot system.
 * Used for vehicle entry and parking slot assignment.
 */
public class EntranceTerminal extends Terminal implements VehicleEntryCapable {
    private final ParkingLotService parkingLotService;

    /**
     * Constructor for EntranceTerminal.
     *
     * @param terminalNumber unique identifier for the entrance terminal
     * @param floorNumber the floor number where this terminal is located
     * @param parkingLotService the parking lot service to use for parking operations
     * @throws IllegalArgumentException if terminalNumber is null/empty or floorNumber is negative
     */
    public EntranceTerminal(String terminalNumber, int floorNumber, ParkingLotService parkingLotService) {
        super(terminalNumber, floorNumber);
        this.parkingLotService = parkingLotService;
    }

    /**
     * Returns the terminal type for entrance terminals.
     *
     * @return TerminalType.ENTRANCE
     */
    @Override
    public TerminalType getTerminalType() {
        return TerminalType.ENTRANCE;
    }

    /**
     * Returns the Parking Ticket for parked vehicles.
     * @throws ParkingSlotUnavailableException if no parking slot is available
     * @return TerminalType.ENTRANCE
     */
    @Override
    public ParkingTicket parkVehicle(Vehicle vehicle) {
        return parkingLotService.parkVehicle(this, vehicle);
    }
}
