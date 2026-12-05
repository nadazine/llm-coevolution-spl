package jab.radar;

import jab.module.Radar;

public class SpotlightLock extends Radar {
    public SpotlightLock(Radar radar) {
        super(radar);
    }

    public void lock() {
        // Implementation for SpotlightLock
        System.out.println("Locking with SpotlightLock");
    }
}