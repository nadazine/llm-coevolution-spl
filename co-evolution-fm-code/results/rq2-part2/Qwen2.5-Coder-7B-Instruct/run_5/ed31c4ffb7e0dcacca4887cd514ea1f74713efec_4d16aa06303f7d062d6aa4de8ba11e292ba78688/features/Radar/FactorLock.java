package jab.radar;

import jab.module.Radar;

public class FactorLock extends Radar {
    public FactorLock(Radar radar) {
        super(radar);
    }

    public void lock() {
        // Implementation for FactorLock
        System.out.println("Locking with FactorLock");
    }
}