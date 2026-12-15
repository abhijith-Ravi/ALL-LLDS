import java.util.List;

public class ParkingFloor {
    List<ParkingSlot> slots;
    int floorNumber;

    public ParkingFloor(int floorNumber, List<ParkingSlot> slots) {
        this.slots = slots;
        this.floorNumber = floorNumber;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public ParkingSlot findAvailableSpot(String vehicleType){
        for(ParkingSlot ps : slots){
            if(!ps.isOccupied() && ps.getSpotType() == vehicleType){
                return ps;
            }
        }
        return null;
    }

    public ParkingSlot parkVehicle(Vehicle vehicle){
        ParkingSlot spot = findAvailableSpot(vehicle.getVehicleType());
        if(spot != null){
            spot.ParkVehicle(vehicle);
            System.out.println("parked succesfully");
            return spot;
        }
        System.out.println("no available spots");
        return null;
    }

    public void vacateSpot(ParkingSlot parkingSlot, Vehicle vehicle){
        if(parkingSlot.isOccupied() && parkingSlot.getVehicle().equals(vehicle)){
            System.out.println("vacate successfull");
        }else{
            System.out.println("already vacant or vehicle didnt match");
        }
    }

}
