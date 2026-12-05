package jab.radar;

import jab.module.Radar;

public class TheInfinityLockRadar extends Radar {
    public TheInfinityLockRadar(Radar radar) {
        super(radar);
    }

    public void lock() {
        // Implementation for TheInfinityLockRadar
        System.out.println("Locking with TheInfinityLockRadar");
    }
}