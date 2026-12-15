public class BasicPricingStrategy implements PricingStrategy{
    @Override
    public double calculatePrice(String vehicleType, int duration, DurationType durationType) {
        switch(vehicleType.toLowerCase()){
            case "car":
                return 10*duration;
            case "bike":
                return 5*duration;
            default :
                return 20*duration;
        }
    }
}
