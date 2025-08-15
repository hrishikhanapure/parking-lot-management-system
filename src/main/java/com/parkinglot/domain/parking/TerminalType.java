package com.parkinglot.domain.parking;

/**
 * Enumeration representing different types of terminals in the parking lot system.
 */
public enum TerminalType {

    /**
     * Terminal used for vehicle entry into the parking lot.
     */
    ENTRANCE("Entrance Terminal"),

    /**
     * Terminal used for vehicle exit from the parking lot.
     */
    EXIT("Exit Terminal");

    private final String displayName;

    /**
     * Constructor for TerminalType enum.
     *
     * @param displayName human-readable name for the terminal type
     */
    TerminalType(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Gets the human-readable display name for this terminal type.
     *
     * @return the display name
     */
    public String getDisplayName() {
        return displayName;
    }
}
