package io.github.mibarn02.Ford;

public enum Models {
    MUSTANG("Mustang"),
    ESCAPE("Escape"),
    FOCUS("Focus"),
    F150("F-150");


    private final String displayName;

    Models(String displayName) {
        this.displayName = displayName;
    }

    public vehicleTypes() {
        return displayName;
    }
}
