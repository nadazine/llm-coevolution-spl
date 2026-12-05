package jab.targeting;

import jab.module.Module;
import jab.module.ModuleBot;

public class RandomTargeting implements Targeting {
    private ModuleBot bot;

    public RandomTargeting(ModuleBot bot) {
        this.bot = bot;
    }

    public void target() {
        // Implement random targeting logic
    }
}