package jab.radar;

import jab.module.Radar;

public class FancyRadar extends Radar {
    private int patterns;

    public FancyRadar(int patterns) {
        this.patterns = patterns;
    }

    @Override
    public void update() {
        // Implementation using patterns
    }
}