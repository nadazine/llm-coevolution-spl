package jab;

import jab.module.*;

default class ModuleBot extends Module {
    Targeting selectedTargeting;

    // Constructor to initialize targeting based on selected feature
    public ModuleBot() {
        // Assume 'selectedTargeting' is initialized based on the feature model selection
        selectedTargeting = new HeadOnTargeting(this); // Example initialization
    }

    public void target() {
        selectedTargeting.target();
    }
}