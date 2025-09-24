package io.github.mibarn02;

public class VehicleTypes {
    PASSENGER("Passenger"),
    MOTORCYCLE(Motorcycle),
    BOAT("Boat)"),
    TRAILER("Trailer");

    private final String displayName;

    VehicleTypes(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String toString() {
        return displayName;
    }

}
