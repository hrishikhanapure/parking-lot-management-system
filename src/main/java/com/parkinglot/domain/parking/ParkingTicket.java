package com.parkinglot.domain.parking;

import com.parkinglot.service.terminal.Terminal;

import java.time.Instant;
import java.time.Duration;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Random;

/**
 * Immutable parking ticket record representing a vehicle's parking session.
 *
 * @param ticketNumber     unique identifier for the ticket
 * @param entryTime        timestamp when vehicle entered
 * @param entranceTerminal terminal where vehicle entered
 * @param parkingSlot      assigned parking slot
 */
public record ParkingTicket(String ticketNumber, Instant entryTime, Terminal entranceTerminal,
                            ParkingSlot parkingSlot, double amountPaid, Instant exitTime) {

    public ParkingTicket {
        if (ticketNumber == null || ticketNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticket number cannot be null or empty");
        }
        if (entryTime == null) {
            throw new IllegalArgumentException("Entry time cannot be null");
        }
        if (entranceTerminal == null) {
            throw new IllegalArgumentException("Entrance terminal cannot be null");
        }
        if (parkingSlot == null) {
            throw new IllegalArgumentException("Parking slot cannot be null");
        }

        // Normalize ticket number
        ticketNumber = ticketNumber.trim().toUpperCase();
    }

    public ParkingTicket(Instant entryTime, Terminal entranceTerminal,
                         ParkingSlot parkingSlot){
        this(generateRandomNumberString(10), entryTime, entranceTerminal, parkingSlot, 0.0, null);
    }

    /**
     * Generates a random string consisting only of digits.
     *
     * @param length The desired length of the random number string.
     * @return A random string of digits.
     */
    private static String generateRandomNumberString(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be a positive integer.");
        }

        String digits = "0123456789";
        StringBuilder sb = new StringBuilder(length);
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(digits.length());
            sb.append(digits.charAt(index));
        }
        return sb.toString();
    }

    /**
     * Gets parking duration with specific exit time as decimal hours.
     */
    public double getParkingHoursDecimal(Instant exitTime) {
        if (exitTime == null) {
            throw new IllegalArgumentException("Exit time cannot be null");
        }
        if (exitTime.isBefore(entryTime)) {
            throw new IllegalArgumentException("Exit time cannot be before entry time");
        }

        Duration duration = Duration.between(entryTime, exitTime);
        return duration.toMinutes() / 60.0;
    }

    /**
     * Creates a new ParkingTicket with payment information.
     *
     * @param amountPaid the amount paid for parking
     * @return new ParkingTicket instance with payment recorded
     */
    public ParkingTicket withPayment(double amountPaid, Instant exitTime) {
        if (amountPaid < 0) {
            throw new IllegalArgumentException("Amount paid cannot be negative");
        }

        return new ParkingTicket(ticketNumber, entryTime, entranceTerminal, parkingSlot, amountPaid, exitTime);
    }

    @Override
    public String toString() {
        String entryTimeInStr = entryTime.atZone(ZoneId.systemDefault())
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        String exitTimeInStr = exitTime != null ? exitTime.atZone(ZoneId.systemDefault())
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) : "-";

        return String.format("ParkingTicket[ticket=%s, entry=%s, exit=%s, terminal=%s, slot=%s, paid=Rs. %.2f]",
                ticketNumber, entryTimeInStr, exitTimeInStr, entranceTerminal.getTerminalNumber(), parkingSlot.getSlotNumber(), amountPaid);
    }
}
