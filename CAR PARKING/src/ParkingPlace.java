import java.util.List;

public class ParkingPlace {
    List<ParkingFloor> floors;

    public ParkingPlace(List<ParkingFloor> floors) {
        this.floors = floors;
    }

    public ParkingSlot parkVehicle(Vehicle vehicle){
        for(ParkingFloor fl : floors){
            ParkingSlot spot = fl.parkVehicle(vehicle);
            if(spot != null){
                return spot;
            }
        }
        return null;
    }

    public void vacate(ParkingFloor floor, ParkingSlot spot, Vehicle vehicle){
        floor.vacateSpot(spot, vehicle);
    }
}
