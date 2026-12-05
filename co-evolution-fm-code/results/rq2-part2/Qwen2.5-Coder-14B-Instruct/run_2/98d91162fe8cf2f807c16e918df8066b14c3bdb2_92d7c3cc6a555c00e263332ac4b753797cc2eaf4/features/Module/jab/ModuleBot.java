package jab;

import jab.module.Module;
import jab.module.SelectEnemy;
import jab.module.Targeting;
import jab.module.Gun;

public class ModuleBot extends Module {
    Targeting targeting;
    Gun gun;

    public ModuleBot() {
        // Choose targeting strategy
        targeting = new GuessFactorTargeting(this);

        // Choose gun strategy
        gun = new FireWhenEnemyCloseGun(this);
    }

    public void executeTurn() {
        targeting.target();
        gun.fire();
    }
}