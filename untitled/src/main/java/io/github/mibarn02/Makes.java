package io.github.mibarn02;

public enum Makes {
    TOYOTA("Toyota"),
    FORD("Ford"),
    TESLA("Tesla"),
    HONDA("Honda"),
    CHEVROLET("Chevrolet");

    private final String displayName;

    Makes(String displayName) {
        this.displayName = displayName;
    }

    String getDisplayName() {
        return displayName;
    }
}
