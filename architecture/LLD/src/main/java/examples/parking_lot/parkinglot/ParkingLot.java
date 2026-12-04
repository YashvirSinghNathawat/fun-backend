package examples.parking_lot.parkinglot;

import examples.parking_lot.entity.Ticket;
import examples.parking_lot.entity.Vehicle;
import examples.parking_lot.payment.PaymentStrategy;

public class ParkingLot {
    private final EntryGate entryGate;
    private final ExitGate exitGate;
    private final ParkingBuilding building;

    public ParkingLot(EntryGate entryGate, ExitGate exitGate, ParkingBuilding building) {
        this.entryGate = entryGate;
        this.exitGate = exitGate;
        this.building = building;
    }

    public Ticket vehicleArrives(Vehicle vehicle) {
        return entryGate.enter(building, vehicle);
    }

    public void vehicleExits(Ticket ticket, PaymentStrategy strategy) {
        exitGate.completeExit(building, ticket, strategy);
    }
}
