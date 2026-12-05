package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class PatternMatching implements Targeting {

    private Module bot;

    public PatternMatching(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implementation for Pattern Matching
    }
}