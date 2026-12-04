package examples.parking_lot.LookupStrategy;

import examples.parking_lot.entity.ParkingSpot;

import java.util.List;

public interface ParkingLotLookupStrategy {
    ParkingSpot selectSpot(List<ParkingSpot> parkingSpotList);
}
