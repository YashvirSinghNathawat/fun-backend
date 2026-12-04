package examples.parking_lot.parkinglot;

import examples.parking_lot.entity.ParkingSpot;
import examples.parking_lot.entity.Ticket;
import examples.parking_lot.entity.Vehicle;

import java.time.LocalDateTime;
import java.util.List;

public class ParkingBuilding {
    public final List<ParkingLevel> levels;

    public ParkingBuilding(List<ParkingLevel> levels) {
        this.levels = levels;
    }

    public Ticket allocate(Vehicle vehicle) {
        for (ParkingLevel level: levels) {
            if (level.hasAvailability(vehicle.getVehicleType())) {
                ParkingSpot spot = level.park(vehicle.getVehicleType());
                if (spot != null) {
                    Ticket ticket = new Ticket(vehicle, level, spot, LocalDateTime.now());
                    System.out.println("Parking allocated at level: "
                            + level.getLevelNumber()
                            + " spot: " + spot.getSpotID());
                    return ticket;
                }
            }
        }
        throw new RuntimeException("Parking Full");
    }

    public void release(Ticket ticket) {
        ticket.getLevel().unPark(ticket.getVehicle().getVehicleType(), ticket.getSpot());
    }
}
