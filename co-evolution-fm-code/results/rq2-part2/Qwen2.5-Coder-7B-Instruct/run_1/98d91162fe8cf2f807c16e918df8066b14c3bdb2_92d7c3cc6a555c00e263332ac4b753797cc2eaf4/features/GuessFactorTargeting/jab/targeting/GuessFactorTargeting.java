package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class GuessFactorTargeting implements Targeting {
    private Module bot;

    public GuessFactorTargeting(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implement logic to guess factor targeting
    }
}