public abstract class ParkingSlot {
    Vehicle vehicle;
    boolean isOccupied;
    int spotNumber;
    String spotType;

    public ParkingSlot(int spotNumber, String spotType) {
        this.vehicle = null;
        this.isOccupied = false;
        this.spotNumber = spotNumber;
        this.spotType = spotType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public String getSpotType() {
        return spotType;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public abstract boolean canParkVehicle(Vehicle vehicle);

    public boolean ParkVehicle(Vehicle vehicle){
        if(isOccupied()){
            System.out.println("already occupied");
            return false;
        }
        if(!canParkVehicle(vehicle)){
            System.out.println("size diff");
            return false;
        }

        this.vehicle = vehicle;
        this.isOccupied = true;
        return true;
    }

    public boolean vacate(){
        if(isOccupied()){
            throw new IllegalStateException("already occupied");
//            return false;
        }

        this.vehicle = null;
        this.isOccupied = false;
        return true;
    }




}
