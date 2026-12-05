package jab.radar;

import jab.module.Radar;

public class TurnMultiplierLock extends Radar {
    public TurnMultiplierLock(Radar radar) {
        super(radar);
    }

    public void lock() {
        // Implementation for TurnMultiplierLock
        System.out.println("Locking with TurnMultiplierLock");
    }
}