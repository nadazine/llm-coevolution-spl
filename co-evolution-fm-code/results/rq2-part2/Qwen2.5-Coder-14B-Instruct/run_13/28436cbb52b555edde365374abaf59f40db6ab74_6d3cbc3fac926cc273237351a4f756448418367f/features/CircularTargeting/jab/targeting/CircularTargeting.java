package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class CircularTargeting implements Targeting {

    private Module bot;

    public CircularTargeting(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implementation for Circular Targeting
    }
}