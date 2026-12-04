package examples.parking_lot.parkinglot;

import examples.parking_lot.entity.ParkingSpot;
import examples.parking_lot.enums.VehicleType;
import examples.parking_lot.spotManagers.ParkingSpotManager;

import java.util.Map;

public class ParkingLevel {
    Map<VehicleType, ParkingSpotManager> managers;
    int levelNumber;

    public ParkingLevel(Map<VehicleType, ParkingSpotManager> managers, int levelNumber) {
        this.managers = managers;
        this.levelNumber = levelNumber;
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public boolean hasAvailability(VehicleType type) {
        ParkingSpotManager manager = managers.get(type);
        return manager.hasFreeSlot();
    }

    public ParkingSpot park(VehicleType vehicleType) {
        ParkingSpotManager manager = managers.get(vehicleType);
        if (manager == null) {
            throw new IllegalArgumentException("No Parking Available for Vehicle Type : " + vehicleType);
        }
        return manager.park();
    }

    public void unPark(VehicleType vehicleType, ParkingSpot spot) {
        ParkingSpotManager manager = managers.get(vehicleType);
        if (manager != null) {
            manager.unPark(spot);
        }
    }
}
