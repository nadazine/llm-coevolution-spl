package jab.radar;

import jab.module.Radar;

public class SpinningRadar extends Radar {
    public SpinningRadar(Radar radar) {
        super(radar);
    }

    public void lock() {
        // Implementation for SpinningRadar
        System.out.println("SpinningLock");
    }
}