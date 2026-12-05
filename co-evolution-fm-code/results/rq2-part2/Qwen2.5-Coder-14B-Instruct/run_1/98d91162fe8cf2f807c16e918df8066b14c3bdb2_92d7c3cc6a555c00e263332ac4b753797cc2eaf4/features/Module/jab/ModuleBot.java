package features.Module.jab;

import features.GuessFactorTargeting.jab.targeting.GuessFactorTargeting;
import features.FireWhenEnemyCloseGun.jab.gun.FireWhenEnemyCloseGun;
import jab.module.Module;

public class ModuleBot extends Module {

    Targeting targeting;
    Gun gun;

    public ModuleBot() {
        // Initialize Targeting based on selected feature
        targeting = new GuessFactorTargeting(this);

        // Initialize Gun based on selected feature
        gun = new FireWhenEnemyCloseGun(this);
    }
}