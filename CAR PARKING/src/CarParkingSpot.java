public class CarParkingSpot extends ParkingSlot {


    public CarParkingSpot(int spotNumber) {
        super(spotNumber, "car");
    }

    @Override
    public boolean canParkVehicle(Vehicle vehicle) {
        return vehicle.getVehicleType().toLowerCase().equals("car");
    }
}
