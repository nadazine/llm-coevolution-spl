package jab;

import jab.module.Module;

public class ModuleBot extends Module {

    public ModuleBot() {
        // Initialize targeting options based on selected features
        // Example: selectTargetingOption(new PredictiveTargeting(this));
    }

    public void selectTargetingOption(Targeting targeting) {
        this.targeting = targeting;
    }

    private Targeting targeting;

}