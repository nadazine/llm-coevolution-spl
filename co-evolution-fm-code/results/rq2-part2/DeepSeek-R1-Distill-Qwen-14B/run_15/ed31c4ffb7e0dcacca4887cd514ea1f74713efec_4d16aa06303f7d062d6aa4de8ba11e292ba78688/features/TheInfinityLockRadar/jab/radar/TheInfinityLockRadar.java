package jab.radar;

import jab.module.Radar;

public class TheInfinityLockRadar extends Radar {
    private double lockFactor;

    public TheInfinityLockRadar(double lockFactor) {
        this.lockFactor = lockFactor;
    }

    @Override
    public void update() {
        // Implementation with lockFactor
    }
}