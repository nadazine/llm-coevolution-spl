package jab;

import jab.module.Targeting;

public class ModuleBot extends Module {
    Targeting selectedTargeting;

    public ModuleBot() {
        // Initialize targeting strategies
        selectedTargeting = new HeadOnTargeting(this);
        // Other initializations
    }

    public void changeTargetingStrategy(Targeting strategy) {
        selectedTargeting = strategy;
    }

    public void executeTargeting() {
        selectedTargeting.target();
    }

    // Other methods and constructors
}