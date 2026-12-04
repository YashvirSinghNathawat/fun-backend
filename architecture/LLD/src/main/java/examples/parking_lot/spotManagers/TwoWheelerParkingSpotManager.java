package examples.parking_lot.spotManagers;

import examples.parking_lot.LookupStrategy.ParkingLotLookupStrategy;
import examples.parking_lot.entity.ParkingSpot;

import java.util.List;

public class TwoWheelerParkingSpotManager extends ParkingSpotManager{
    public TwoWheelerParkingSpotManager(List<ParkingSpot> parkingSpotList, ParkingLotLookupStrategy parkingLotLookupStrategy) {
        super(parkingSpotList, parkingLotLookupStrategy);
    }
}
