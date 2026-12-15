package Models;

import enums.CATEGORY;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Doctor {
    private final UUID id;
    private String name;
    private CATEGORY category;

    private final Map<String, Boolean> Availability = new HashMap<>();


    private double rating;

    public Doctor(UUID id, String name, CATEGORY category, double rating) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.rating = rating;
    }

    public UUID getId() {
        return id;
    }

    public CATEGORY getCategory() {
        return category;
    }
}
