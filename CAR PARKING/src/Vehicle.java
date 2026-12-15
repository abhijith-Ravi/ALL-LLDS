public abstract class Vehicle {
    String licensePlate;
    String vehicleType;
    PricingStrategy pricingStrategy;

    public Vehicle(String licensePlate, String vehicleType, PricingStrategy pricingStrategy) {
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
        this.pricingStrategy = pricingStrategy;
    }

    public String getVehicleType() {
        return vehicleType;
    }
    public double calculateFee(int durationTime, DurationType durationType){
        return pricingStrategy.calculatePrice(vehicleType, durationTime, durationType);
    }
}
