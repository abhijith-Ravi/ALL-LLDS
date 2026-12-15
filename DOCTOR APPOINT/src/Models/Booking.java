package Models;

import java.util.UUID;

public class Booking {
    private UUID uuid;
    private UUID uuidp;
    private UUID uuidd;

    private String slot;

    public Booking(UUID uuid, UUID uuidp, UUID uuidd, String slot) {
        this.uuid = uuid;
        this.uuidp = uuidp;
        this.uuidd = uuidd;
        this.slot = slot;
    }
}
