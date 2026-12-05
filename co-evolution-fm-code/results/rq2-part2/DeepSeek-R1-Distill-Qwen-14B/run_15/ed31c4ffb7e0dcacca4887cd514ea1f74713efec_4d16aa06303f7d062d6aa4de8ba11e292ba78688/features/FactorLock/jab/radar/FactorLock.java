package jab.radar;

import jab.module.Radar;

public class FactorLock extends Radar {
    private double factor;

    public FactorLock(double factor) {
        this.factor = factor;
    }

    @Override
    public void update() {
        // Implementation with factor
    }
}