public interface PricingStrategy {
    public double calculatePrice(String vehicleType, int duration, DurationType durationType);

}
