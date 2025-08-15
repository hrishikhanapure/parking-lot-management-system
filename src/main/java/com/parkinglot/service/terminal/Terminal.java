package com.parkinglot.service.terminal;

import com.parkinglot.domain.parking.TerminalType;
import java.util.Objects;

/**
 * Abstract base class representing a terminal in the parking lot system.
 * Terminals are entry/exit points for vehicles.
 */
public abstract class Terminal {

    private final String terminalNumber;
    private final int floorNumber;

    /**
     * Constructor for Terminal.
     *
     * @param terminalNumber unique identifier for the terminal
     * @param floorNumber the floor number where this terminal is located
     * @throws IllegalArgumentException if terminalNumber is null/empty or floorNumber is negative
     */
    public Terminal(String terminalNumber, int floorNumber) {
        if (terminalNumber == null || terminalNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Terminal number cannot be null or empty");
        }
        if (floorNumber < 0) {
            throw new IllegalArgumentException("Floor number cannot be negative");
        }
        this.terminalNumber = terminalNumber.trim().toUpperCase();
        this.floorNumber = floorNumber;
    }

    /**
     * Gets the terminal number.
     *
     * @return the terminal number
     */
    public String getTerminalNumber() {
        return terminalNumber;
    }

    /**
     * Gets the floor number where this terminal is located.
     *
     * @return the floor number
     */
    public int getFloorNumber() {
        return floorNumber;
    }

    /**
     * Abstract method to get the terminal type.
     * Must be implemented by all concrete terminal classes.
     *
     * @return the type of this terminal
     */
    public abstract TerminalType getTerminalType();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Terminal terminal = (Terminal) obj;
        return Objects.equals(terminalNumber, terminal.terminalNumber) &&
               floorNumber == terminal.floorNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(terminalNumber, floorNumber);
    }

    @Override
    public String toString() {
        return String.format("%s{terminalNumber='%s', floor=%d, type=%s}",
                           getClass().getSimpleName(),
                           terminalNumber,
                           floorNumber,
                           getTerminalType());
    }
}
