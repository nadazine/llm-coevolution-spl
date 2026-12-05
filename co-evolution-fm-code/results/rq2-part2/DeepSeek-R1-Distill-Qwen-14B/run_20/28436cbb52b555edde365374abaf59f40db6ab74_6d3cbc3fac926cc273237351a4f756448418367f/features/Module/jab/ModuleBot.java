package jab;

import jab.module.Module;
import jab.targeting.*;

public class ModuleBot extends Module {
    Targeting targeting;

    public ModuleBot() {
        // Initialize targeting based on selected features
        targeting = new HeadOnTargeting(this);
        // Additional targeting features can be initialized here
    }

    public void update() {
        super.update();
        targeting.aim();
    }
}