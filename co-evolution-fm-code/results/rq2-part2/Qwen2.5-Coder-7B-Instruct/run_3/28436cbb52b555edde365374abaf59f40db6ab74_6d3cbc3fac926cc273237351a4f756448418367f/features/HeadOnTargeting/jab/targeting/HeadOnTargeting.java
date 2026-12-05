package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class HeadOnTargeting implements Targeting {
    private Module module;

    public HeadOnTargeting(Module module) {
        this.module = module;
    }

    public void target() {
        // Existing implementation
    }
}