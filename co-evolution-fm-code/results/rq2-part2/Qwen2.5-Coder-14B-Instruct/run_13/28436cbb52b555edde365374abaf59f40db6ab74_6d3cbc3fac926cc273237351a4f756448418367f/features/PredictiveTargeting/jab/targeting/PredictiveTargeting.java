package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class PredictiveTargeting implements Targeting {

    private Module bot;

    public PredictiveTargeting(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implementation for Predictive Targeting
    }
}