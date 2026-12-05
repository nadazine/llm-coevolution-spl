package jab.targeting;

import jab.module.Module;

public class NoTargeting extends Targeting {
    public NoTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void calculateTarget() {
        // Implementation for No Targeting
    }
}