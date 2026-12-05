package jab;

import jab.module.Module;

public class ModuleBot extends Module {
    Targeting selectedTargeting;

    public ModuleBot() {
        // Initialize with default or selected targeting
        this.selectedTargeting = new HeadOnTargeting(this);
    }
}