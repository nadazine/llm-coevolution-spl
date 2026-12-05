package jab.radar;

import jab.module.Radar;

public class TurnMultiplierLock extends Radar {
    private double turnMultiplier;

    public TurnMultiplierLock(double turnMultiplier) {
        this.turnMultiplier = turnMultiplier;
    }

    @Override
    public void update() {
        // Implementation with turnMultiplier
    }
}