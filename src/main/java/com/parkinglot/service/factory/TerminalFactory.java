package com.parkinglot.service.factory;

import com.parkinglot.service.ParkingLotService;
import com.parkinglot.service.terminal.EntranceTerminal;
import com.parkinglot.service.terminal.ExitTerminal;

public class TerminalFactory {

    private static void ValidateInput(String terminalNumber, int floorNumber, ParkingLotService parkingLotService) {
        if (terminalNumber == null || terminalNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Terminal number cannot be null or empty");
        }

        if (floorNumber < 0) {
            throw new IllegalArgumentException("Floor number cannot be negative");
        }

        if (parkingLotService == null) {
            throw new IllegalArgumentException("Parking lot service cannot be null");
        }
    }

    public static EntranceTerminal createEntranceTerminal(String terminalNumber, int floorNumber,
                                                  ParkingLotService parkingLotService) {

        ValidateInput(terminalNumber, floorNumber, parkingLotService);

        return new EntranceTerminal(terminalNumber, floorNumber, parkingLotService);
    }

    public static ExitTerminal createExitTerminal(String terminalNumber, int floorNumber,
                                              ParkingLotService parkingLotService) {
        ValidateInput(terminalNumber, floorNumber, parkingLotService);

        return new ExitTerminal(terminalNumber, floorNumber, parkingLotService);
    }
}
