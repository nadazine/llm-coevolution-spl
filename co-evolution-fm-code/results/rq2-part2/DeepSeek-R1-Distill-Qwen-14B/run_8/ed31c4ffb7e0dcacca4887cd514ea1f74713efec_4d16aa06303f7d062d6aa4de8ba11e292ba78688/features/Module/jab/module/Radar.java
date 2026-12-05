package jab.module;

public class Radar {
    public static final int DEFAULT_LOCK_TYPE = 0;
    public static final int THE_INFINITY_LOCK = 1;
    public static final int WIDTH_LOCK = 2;
    public static final int TURN_MULTIPLIER_LOCK = 3;
    public static final int LAZY_LOCK = 4;
    public static final int SPOTLIGHT_LOCK = 5;
    public static final int FANCY_RADAR = 6;
    public static final int FACTOR_LOCK = 7;

    public Radar() {
        // Default constructor
    }

    public void setLockType(int lockType) {
        // Implementation for setting lock type
    }

    public int getLockType() {
        return DEFAULT_LOCK_TYPE;
    }

    // Other radar methods can be added here
}