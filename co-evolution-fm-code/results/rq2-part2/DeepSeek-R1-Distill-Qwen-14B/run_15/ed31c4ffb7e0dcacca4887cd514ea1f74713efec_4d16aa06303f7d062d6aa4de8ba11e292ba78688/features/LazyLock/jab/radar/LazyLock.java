package jab.radar;

import jab.module.Radar;

public class LazyLock extends Radar {
    private boolean isActive;

    public LazyLock() {
        isActive = true;
    }

    @Override
    public void update() {
        if (isActive) {
            // Implementation
        }
    }
}