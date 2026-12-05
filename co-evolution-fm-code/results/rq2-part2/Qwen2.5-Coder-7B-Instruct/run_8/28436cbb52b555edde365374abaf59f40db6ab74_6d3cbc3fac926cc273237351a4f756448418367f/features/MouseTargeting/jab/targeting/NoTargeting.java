package jab.targeting;

import jab.module.Module;
import jab.module.ModuleBot;

public class NoTargeting implements Targeting {
    private ModuleBot bot;

    public NoTargeting(ModuleBot bot) {
        this.bot = bot;
    }

    public void target() {
        // Implement no targeting logic
    }
}