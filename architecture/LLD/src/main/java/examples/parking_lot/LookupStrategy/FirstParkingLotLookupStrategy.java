package examples.parking_lot.LookupStrategy;

import examples.parking_lot.entity.ParkingSpot;

import java.util.List;

public class FirstParkingLotLookupStrategy implements ParkingLotLookupStrategy{
    @Override
    public ParkingSpot selectSpot(List<ParkingSpot> parkingSpotList) {
        return parkingSpotList.stream()
                .filter(ParkingSpot::isSlotFree)
                .findFirst()
                .orElse(null);
    }
}
