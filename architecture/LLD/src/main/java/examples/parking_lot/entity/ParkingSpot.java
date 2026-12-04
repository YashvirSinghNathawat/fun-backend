package examples.parking_lot.entity;

public class ParkingSpot {
    private String spotID;
    private boolean isFree;

    public ParkingSpot(String spotID) {
        this.spotID = spotID;
        this.isFree = true;
    }

    public void occupySlot() {
        isFree = true;
    }

    public void releaseSlot() {
        isFree = false;
    }

    public String getSpotID() {
        return spotID;
    }

    public boolean isSlotFree() {
        return isFree;
    }
}
