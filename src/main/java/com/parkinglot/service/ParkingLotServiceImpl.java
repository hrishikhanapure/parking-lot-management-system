package com.parkinglot.service;

import com.parkinglot.domain.parking.ParkingLot;
import com.parkinglot.domain.parking.ParkingSlot;
import com.parkinglot.domain.parking.ParkingTicket;
import com.parkinglot.domain.parking.TerminalType;
import com.parkinglot.exception.InvalidTicketException;
import com.parkinglot.exception.ParkingSlotUnavailableException;
import com.parkinglot.service.pricecalculator.PriceCalculationService;
import com.parkinglot.service.slotstrategy.ParkingSlotStrategy;
import com.parkinglot.service.terminal.Terminal;
import com.parkinglot.domain.vehicle.Vehicle;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingLotServiceImpl implements ParkingLotService {
    private final ParkingLot parkingLot;
    private final ParkingSlotStrategy parkingSlotStrategy;
    private Map<String, ParkingTicket> parkingTickets;
    private final PriceCalculationService priceCalculationService;

    public ParkingLotServiceImpl(ParkingLot parkingLot, ParkingSlotStrategy parkingSlotStrategy, PriceCalculationService priceCalculationService) {
        this.parkingLot = parkingLot;
        this.parkingSlotStrategy = parkingSlotStrategy;
        this.parkingTickets = new ConcurrentHashMap<>();
        this.priceCalculationService = priceCalculationService;
    }

    @Override
    public ParkingTicket parkVehicle(Terminal entranceTerminal, Vehicle vehicle) {
        // Input validation
        if (entranceTerminal == null) {
            throw new IllegalArgumentException("Entrance terminal cannot be null");
        }
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }
        if (entranceTerminal.getTerminalType() != TerminalType.ENTRANCE) {
            throw new IllegalArgumentException("Invalid terminal type: " + entranceTerminal.getTerminalType());
        }

        Optional<ParkingSlot> parkingSlot = parkingSlotStrategy.getParkingSlot(
                entranceTerminal, vehicle.getVehicleType());
        if (parkingSlot.isEmpty()) {
            throw new ParkingSlotUnavailableException(
                    "No parking slot available for " + vehicle.getVehicleType() +
                            " on floor " + entranceTerminal.getFloorNumber()); // ✅ Specific exception
        }

        parkingSlot.get().parkVehicle(vehicle);

        ParkingTicket parkingTicket = new ParkingTicket(Instant.now(), entranceTerminal, parkingSlot.get());
        parkingTickets.put(parkingTicket.ticketNumber(), parkingTicket);

        return parkingTicket;
    }

    @Override
    public ParkingTicket getParkingTicket(String ticketNumber) {
        // Input validation
        if (ticketNumber == null || ticketNumber.trim().isEmpty()) {
            throw new InvalidTicketException("Ticket number cannot be null or empty");
        }

        // Single efficient lookup
        ParkingTicket ticket = this.parkingTickets.get(ticketNumber);

        // Handle not found case
        if (ticket == null) {
            throw new InvalidTicketException("Invalid ticket number: " + ticketNumber);
        }

        return ticket;
    }

    @Override
    public ParkingTicket unparkVehicle(ParkingTicket parkingTicket, Instant exitTime) {

        // Handle not found case
        if (parkingTicket == null) {
            throw new InvalidTicketException("Invalid Parking ticket");
        }

        double price = priceCalculationService.calculatePrice(parkingTicket, exitTime);

        parkingSlotStrategy.releaseParkingSlot(parkingTicket.entranceTerminal(), parkingTicket.parkingSlot());
        ParkingTicket paidParkingTicket = parkingTicket.withPayment(price, exitTime);
        parkingTickets.remove(parkingTicket.ticketNumber());

        return paidParkingTicket;

    }
}
