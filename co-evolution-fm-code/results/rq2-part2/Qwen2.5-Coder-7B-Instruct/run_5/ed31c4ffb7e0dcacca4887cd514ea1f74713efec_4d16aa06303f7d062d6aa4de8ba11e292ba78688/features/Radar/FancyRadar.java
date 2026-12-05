package jab.radar;

import jab.module.Radar;

public class FancyRadar extends Radar {
    public FancyRadar(Radar radar) {
        super(radar);
    }

    public void lock() {
        // Implementation for FancyRadar
        System.out.println("Locking with FancyRadar");
    }
}