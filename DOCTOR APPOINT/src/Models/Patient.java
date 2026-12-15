package Models;

import java.util.UUID;

public class Patient {
    private final UUID uuid;
    private String name;

    public Patient(UUID uuid, String name) {
        this.uuid = uuid;
        this.name = name;
    }
}
