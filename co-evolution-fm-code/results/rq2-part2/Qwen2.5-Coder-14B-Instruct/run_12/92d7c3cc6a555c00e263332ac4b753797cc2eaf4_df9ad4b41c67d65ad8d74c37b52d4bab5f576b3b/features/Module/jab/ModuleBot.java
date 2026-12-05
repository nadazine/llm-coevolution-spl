package jab;

import jab.module.Module;

public class ModuleBot extends Module {
    public ModuleBot() {
        // Feature instantiation based on the updated feature model
        addFeature(new featueres.jab.movement.BulletShielding(this));
        addFeature(new featueres.jab.targeting.GuessFactorTargeting(this));
        // Other features...
    }
}