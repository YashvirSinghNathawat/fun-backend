package examples.parking_lot.spotManagers;

import examples.parking_lot.LookupStrategy.ParkingLotLookupStrategy;
import examples.parking_lot.entity.ParkingSpot;

import java.util.List;

public class FourWheelerParkingSpotManager extends ParkingSpotManager{
    FourWheelerParkingSpotManager(List<ParkingSpot> parkingSpotList, ParkingLotLookupStrategy parkingLotLookupStrategy) {
        super(parkingSpotList, parkingLotLookupStrategy);
    }
}
