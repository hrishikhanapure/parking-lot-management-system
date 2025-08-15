package com.parkinglot;

import com.parkinglot.domain.parking.*;
import com.parkinglot.domain.vehicle.Bike;
import com.parkinglot.domain.vehicle.Car;
import com.parkinglot.domain.vehicle.Vehicle;
import com.parkinglot.service.ParkingLotService;
import com.parkinglot.domain.vehicle.VehicleType;
import com.parkinglot.service.factory.TerminalFactory;
import com.parkinglot.service.terminal.EntranceTerminal;
import com.parkinglot.service.terminal.ExitTerminal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
        SpringApplication.run(DemoApplication.class, args);

        int numberOfFloors = 3;

        // 1. Create parking lot configuration
        Map<Integer, ParkingFloor> parkingFloors = createParkingFloors(numberOfFloors);
        Map<VehicleType, List<Double>> pricing = createPricingConfiguration();

        // 2. Build parking lot service
        ParkingLotService parkingLotService = ParkingLot.getBuilder("Mall Parking")
                .setNumberOfFloors(3)
                .setParkingFloors(parkingFloors)
                .setPricePerHour(pricing)
                .setParkingSlotStrategy(ParkingSlotStrategyType.NEAREST)
                .build();

        // 3. Create terminals (public interface)
        EntranceTerminal entrance1 = TerminalFactory.createEntranceTerminal(
                "E1", 1, parkingLotService);
        EntranceTerminal entrance2 = TerminalFactory.createEntranceTerminal(
                "E2", 1, parkingLotService);

        ExitTerminal exit1 = TerminalFactory.createExitTerminal(
                "X1", 2, parkingLotService);
        ExitTerminal exit2 = TerminalFactory.createExitTerminal(
                "X2", 2, parkingLotService);

        // 4. Simulate parking operations
        demonstrateParkingOperations(entrance1, entrance2, exit1, exit2);
    }

    private static void demonstrateParkingOperations(
            EntranceTerminal entrance1, EntranceTerminal entrance2,
            ExitTerminal exit1, ExitTerminal exit2) {

        try {

            Random random = new Random();

            // Vehicle entry
            Vehicle car1 = new Car("ABC123");
            Vehicle car2 = new Car("XYZ789");
            Vehicle car3 = new Car("AAA777");
            Vehicle bike1 = new Bike("BIKE001");

            System.out.println("=== VEHICLE ENTRY ===");
            ParkingTicket ticket1 = entrance1.parkVehicle(car1);
            System.out.println("Vehicle Parked: " + ticket1);

            ParkingTicket ticket2 = entrance2.parkVehicle(car2);
            System.out.println("Vehicle Parked: " + ticket2);

            ParkingTicket ticket3 = entrance1.parkVehicle(bike1);
            System.out.println("Vehicle Parked: " + ticket3);

            ParkingTicket ticket4 = entrance2.parkVehicle(car3);
            System.out.println("Vehicle Parked: " + ticket4);

            // Simulate some time passing
            Thread.sleep(2000);

            System.out.println("\n=== VEHICLE EXIT ===");
            ParkingTicket paidTicket1 = exit1.unparkVehicle(
                    ticket1.ticketNumber(), Instant.now().plus(3, ChronoUnit.HOURS));
            ParkingTicket paidTicket2 = exit2.unparkVehicle(
                    ticket2.ticketNumber(), Instant.now().plus(1, ChronoUnit.HOURS));
            ParkingTicket paidTicket3 = exit2.unparkVehicle(
                    ticket3.ticketNumber(), Instant.now().plus(5, ChronoUnit.HOURS));

            System.out.println("Vehicles exited:");
            System.out.println("- " + paidTicket1 + " (Paid: Rs. " + paidTicket1.amountPaid() + ")");
            System.out.println("- " + paidTicket2 + " (Paid: Rs. " + paidTicket2.amountPaid() + ")");
            System.out.println("- " + paidTicket3 + " (Paid: Rs. " + paidTicket3.amountPaid() + ")");

        } catch (Exception e) {
            System.err.println("Error during parking operations: " + e.getMessage());
        }
    }

    private static Map<Integer, ParkingFloor> createParkingFloors(int numberOfFloors) {
        Map<Integer, ParkingFloor> floors = new HashMap<>();

        for (int i = 1; i <= numberOfFloors; i++) {
            // Create parking slots for each floor
            Map<VehicleType, List<ParkingSlot>> slotsByType = new HashMap<>();

            // Car slots
            List<ParkingSlot> carSlots = new ArrayList<>();
            for (int j = 1; j <= 2; j++) {
                carSlots.add(new ParkingSlot("C" + i + "-" + j, VehicleType.CAR, i, j));
            }
            slotsByType.put(VehicleType.CAR, carSlots);

            // Bike slots
            List<ParkingSlot> bikeSlots = new ArrayList<>();
            for (int j = 1; j <= 2; j++) {
                bikeSlots.add(new ParkingSlot("B" + i + "-" + j, VehicleType.BIKE, i, j));
            }
            slotsByType.put(VehicleType.BIKE, bikeSlots);

            floors.put(i, ParkingFloor.getBuilder(i)
                    .numberOfEntranceTerminals(2)
                    .numberOfExitTerminals(2)
                    .parkingSlotsByVehicleType(slotsByType)
                    .build());
        }

        return floors;
    }

    private static Map<VehicleType, List<Double>> createPricingConfiguration() {
        Map<VehicleType, List<Double>> pricing = new HashMap<>();

        // Car pricing: $5 first hour, $3 subsequent hours
        pricing.put(VehicleType.CAR, List.of(5.0, 3.0));

        // Bike pricing: $2 first hour, $1 subsequent hours
        pricing.put(VehicleType.BIKE, List.of(2.0, 1.0));

        // Large vehicle pricing: $10 first hour, $7 subsequent hours
        pricing.put(VehicleType.LARGE, List.of(10.0, 7.0));

        return pricing;
    }
}
