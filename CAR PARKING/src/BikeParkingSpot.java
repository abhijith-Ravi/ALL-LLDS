public class BikeParkingSpot extends ParkingSlot{
    public BikeParkingSpot(int spotNumber) {
        super(spotNumber, "bike");
    }

    @Override
    public boolean canParkVehicle(Vehicle vehicle) {
        return vehicle.getVehicleType().toLowerCase().equals("bike");
    }
}
