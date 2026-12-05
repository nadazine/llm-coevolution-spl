package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class RandomTargeting implements Targeting {

    private Module bot;

    public RandomTargeting(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implementation for Random Targeting
    }
}