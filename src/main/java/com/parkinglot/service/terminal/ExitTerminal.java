package com.parkinglot.service.terminal;

import com.parkinglot.domain.parking.ParkingTicket;
import com.parkinglot.domain.parking.TerminalType;
import com.parkinglot.service.ParkingLotService;

import java.time.Instant;

/**
 * Represents an exit terminal in the parking lot system.
 * Used for vehicle exit and parking slot release.
 */
public class ExitTerminal extends Terminal implements VehicleExitCapable {
    private final ParkingLotService parkingLotService;

    /**
     * Constructor for ExitTerminal.
     *
     * @param terminalNumber unique identifier for the exit terminal
     * @param floorNumber the floor number where this terminal is located
     * @param parkingLotService the parking lot service to use for parking operations
     * @throws IllegalArgumentException if terminalNumber is null/empty or floorNumber is negative
     */
    public ExitTerminal(String terminalNumber, int floorNumber, ParkingLotService parkingLotService) {
        super(terminalNumber, floorNumber);
        this.parkingLotService = parkingLotService;
    }

    /**
     * Returns the terminal type for exit terminals.
     *
     * @return TerminalType.EXIT
     */
    @Override
    public TerminalType getTerminalType() {
        return TerminalType.EXIT;
    }

    @Override
    public ParkingTicket unparkVehicle(String ticketNumber, Instant exitTime) {
        if(ticketNumber == null || ticketNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticket number cannot be null or empty");
        }

        ParkingTicket parkingTicket = parkingLotService.getParkingTicket(ticketNumber);

        return parkingLotService.unparkVehicle(parkingTicket, exitTime);
    }
}
