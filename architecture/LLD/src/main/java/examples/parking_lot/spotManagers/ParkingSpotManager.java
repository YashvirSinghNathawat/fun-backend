package examples.parking_lot.spotManagers;

import examples.parking_lot.LookupStrategy.ParkingLotLookupStrategy;
import examples.parking_lot.entity.ParkingSpot;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public abstract class ParkingSpotManager {
    List<ParkingSpot> parkingSpotList;
    ParkingLotLookupStrategy strategy;
    private final ReentrantLock lock = new ReentrantLock(true);

    public ParkingSpotManager(List<ParkingSpot> parkingSpotList, ParkingLotLookupStrategy parkingLotLookupStrategy) {
        this.parkingSpotList = parkingSpotList;
        this.strategy = parkingLotLookupStrategy;
    }

    public ParkingSpot park() {
        lock.lock();
        try {
            ParkingSpot spot = strategy.selectSpot(parkingSpotList);
            if (spot == null) {
                return null;
            }
            spot.occupySlot();
            return spot;
        } finally {
            lock.unlock();
        }
    }

    public void unPark(ParkingSpot spot) {
        lock.lock();
        try {
            spot.releaseSlot();
        } finally {
            lock.unlock();
        }
    }

    public boolean hasFreeSlot() {
        lock.lock();
        try {
            return parkingSpotList.stream().anyMatch(ParkingSpot::isSlotFree);
        } finally {
            lock.unlock();
        }
    }
}
