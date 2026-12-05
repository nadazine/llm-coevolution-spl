package jab.radar;

import jab.module.Radar;

public class SpotlightLock extends Radar {
    private boolean isLocked;

    public SpotlightLock() {
        isLocked = false;
    }

    @Override
    public void update() {
        if (isLocked) {
            // Implementation
        }
    }
}