package Repositories;

import Models.Booking;

import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;

public class BookingRepository {

    private final Map<UUID, Booking> bookingMap = new HashMap<>();

    private final Map<String, Queue<UUID>> waitList = new HashMap<>();

    public void save(Booking booking){

    }
    //delete
    //getBookingBYId
    //findBYDoctor()
    //findByPatient

}
