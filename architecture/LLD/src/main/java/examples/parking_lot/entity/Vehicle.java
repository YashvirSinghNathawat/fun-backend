package examples.parking_lot.entity;
import examples.parking_lot.enums.VehicleType;

public class Vehicle {
    String vechicleId;
    VehicleType vehicleType;

    public Vehicle(String vechicleId, VehicleType vehicleType) {
        this.vechicleId = vechicleId;
        this.vehicleType = vehicleType;
    }

    public String getVechicleId() {
        return vechicleId;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
    
}