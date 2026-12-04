package examples.parking_lot.parkinglot;

import examples.parking_lot.entity.Ticket;
import examples.parking_lot.entity.Vehicle;

public class EntryGate {
    public Ticket enter(ParkingBuilding building, Vehicle vehicle) {
        return building.allocate(vehicle);
    }
}
