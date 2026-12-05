package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class PatternMatchingGun implements Targeting {

    private Module bot;

    public PatternMatchingGun(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implementation for Pattern Matching Gun
    }
}