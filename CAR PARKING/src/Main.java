import java.util.ArrayList;
import java.util.List;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {


        List<ParkingSlot> spots = new ArrayList<>();
        spots.add(new BikeParkingSpot(1));
        spots.add(new CarParkingSpot(2));
        spots.add(new CarParkingSpot(3));
        spots.add(new CarParkingSpot(4));
        spots.add(new BikeParkingSpot(5));

        ParkingFloor fl1 = new ParkingFloor(1, List.of(new BikeParkingSpot(1),
                new CarParkingSpot(2)));
        ParkingFloor fl2 = new ParkingFloor(2, List.of(new BikeParkingSpot(1),
                new CarParkingSpot(2)));

        ParkingPlace ABHIPARKING = new ParkingPlace(List.of(fl1, fl2));

        Vehicle v1 = VehicleFactory.createVehicle("car", "KA082031", new BasicPricingStrategy());

        ParkingSlot slot1 = ABHIPARKING.parkVehicle(v1);

        double price = v1.calculateFee(2, DurationType.HOURLY);

        System.out.println(price);






    }
}