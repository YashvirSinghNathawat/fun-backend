package examples.parking_lot;

import examples.parking_lot.LookupStrategy.FirstParkingLotLookupStrategy;
import examples.parking_lot.LookupStrategy.ParkingLotLookupStrategy;
import examples.parking_lot.entity.ParkingSpot;
import examples.parking_lot.entity.Ticket;
import examples.parking_lot.entity.Vehicle;
import examples.parking_lot.enums.VehicleType;
import examples.parking_lot.parkinglot.EntryGate;
import examples.parking_lot.parkinglot.ExitGate;
import examples.parking_lot.parkinglot.ParkingBuilding;
import examples.parking_lot.parkinglot.ParkingLevel;
import examples.parking_lot.parkinglot.ParkingLot;
import examples.parking_lot.payment.CashPayment;
import examples.parking_lot.payment.UPIPayment;
import examples.parking_lot.pricing.FixedPricingStrategy;
import examples.parking_lot.pricing.PricingStrategy;
import examples.parking_lot.spotManagers.ParkingSpotManager;
import examples.parking_lot.spotManagers.TwoWheelerParkingSpotManager;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLotClient {
    public static void main(String[] args) {

        ParkingLotLookupStrategy lookupStrategy = new FirstParkingLotLookupStrategy();
        Map<VehicleType, ParkingSpotManager> levelonemanagers = new HashMap<>();
        levelonemanagers.put(
                VehicleType.TWO_WHEELER, new TwoWheelerParkingSpotManager(
                        List.of(new ParkingSpot("L1-S1"), new ParkingSpot("L1-S2") ),
                        lookupStrategy
                )
        );
        levelonemanagers.put(
                VehicleType.FOUR_WHEELER, new TwoWheelerParkingSpotManager(
                        List.of(new ParkingSpot("L1-S3"), new ParkingSpot("L1-S4") ),
                        lookupStrategy
                )
        );
        ParkingLevel level1 = new ParkingLevel(levelonemanagers, 1);

        Map<VehicleType, ParkingSpotManager> leveltwomanagers = new HashMap<>();
        leveltwomanagers.put(
                VehicleType.TWO_WHEELER, new TwoWheelerParkingSpotManager(
                        List.of(new ParkingSpot("L2-S1"), new ParkingSpot("L2-S2") ),
                        lookupStrategy
                )
        );
        leveltwomanagers.put(
                VehicleType.FOUR_WHEELER, new TwoWheelerParkingSpotManager(
                        List.of(new ParkingSpot("L2-S3"), new ParkingSpot("L2-S4") ),
                        lookupStrategy
                )
        );
        ParkingLevel level2 = new ParkingLevel(levelonemanagers, 1);

        ParkingBuilding building = new ParkingBuilding(List.of(level1,level2));
        EntryGate entryGate = new EntryGate();
        ExitGate exitGate = new ExitGate(new FixedPricingStrategy());
        ParkingLot parkingLot = new ParkingLot(entryGate, exitGate, building);

        Vehicle bike = new Vehicle("Bike", VehicleType.TWO_WHEELER);
        Vehicle car = new Vehicle("Bike", VehicleType.FOUR_WHEELER);

        Ticket t1 = parkingLot.vehicleArrives(bike);
        Ticket t2 = parkingLot.vehicleArrives(car);

        parkingLot.vehicleExits(t2, new CashPayment());
        parkingLot.vehicleExits(t1, new UPIPayment());
    }
}
