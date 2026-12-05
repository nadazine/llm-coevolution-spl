package jab;

import jab.module.Module;
import jab.module.Targeting;
import jab.targeting.CircularTargeting;
import jab.targeting.HeadOnTargeting;
import jab.targeting.LinearTargeting;
import jab.targeting.MouseTargeting;

public class ModuleBot extends Module {
    Targeting selectedTargeting;

    public ModuleBot() {
        // Default targeting
        selectedTargeting = new HeadOnTargeting(this);
    }

    public void setTargeting(Targeting targeting) {
        this.selectedTargeting = targeting;
    }

    public void execute() {
        selectedTargeting.target();
        // Other bot execution logic
    }
}