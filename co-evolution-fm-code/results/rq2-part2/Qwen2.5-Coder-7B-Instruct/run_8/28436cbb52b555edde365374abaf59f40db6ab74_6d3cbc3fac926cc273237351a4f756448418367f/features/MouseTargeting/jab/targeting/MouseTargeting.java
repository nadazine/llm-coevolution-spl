package jab.targeting;

import jab.module.Module;
import jab.module.ModuleBot;

public class MouseTargeting implements Targeting {
    private ModuleBot bot;

    public MouseTargeting(ModuleBot bot) {
        this.bot = bot;
    }

    public void target() {
        // Implement mouse targeting logic
    }
}