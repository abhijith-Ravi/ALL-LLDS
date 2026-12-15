public class VehicleFactory {
    public static Vehicle createVehicle(String vehicleType, String licensePlate,PricingStrategy pricingStrategy){

        if(vehicleType.toLowerCase() == "car"){
            return new CarVehicle(licensePlate, pricingStrategy);
        }else if(vehicleType.toLowerCase() == "bike"){
            return new BikeVehicle(licensePlate,pricingStrategy);
        }else{
            return null;
        }
    }
}
