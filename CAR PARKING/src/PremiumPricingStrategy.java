public class PremiumPricingStrategy implements PricingStrategy{
    @Override
    public double calculatePrice(String vehicleType, int duration, DurationType durationType) {
        switch(vehicleType.toLowerCase()){
            case "car":
                return 20*duration;
            case "bike":
                return 25*duration;
            default :
                return 220*duration;
        }
    }
}
