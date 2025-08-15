package com.parkinglot.domain.parking;

public enum ParkingSlotStrategyType {

    NEAREST("Nearest Slot Strategy");

    private final String displayName;

    ParkingSlotStrategyType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
