package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class NoTargeting implements Targeting {

    private Module bot;

    public NoTargeting(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implementation for No Targeting
    }
}