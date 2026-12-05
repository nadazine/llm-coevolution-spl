package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class SymbolicPatternMatcher implements Targeting {

    private Module bot;

    public SymbolicPatternMatcher(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implementation for Symbolic Pattern Matcher
    }
}