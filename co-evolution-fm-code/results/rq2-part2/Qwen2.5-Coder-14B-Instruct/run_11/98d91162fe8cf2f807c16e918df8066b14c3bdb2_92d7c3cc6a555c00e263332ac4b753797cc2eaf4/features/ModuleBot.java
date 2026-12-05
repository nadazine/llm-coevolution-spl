package jab;

import jab.module.Module;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        // Initialize new gun features
        addGun(new FireWhenEnemyCloseGun(this));
        addGun(new DistancePowerGun(this));
        addGun(new PowerAccordingToEnergyGun(this));
        addGun(new PowerAccordingToEnemyEnergyGun(this));
        addGun(new ChaseBullet(this));
        addGun(new MinimumPowerGun(this));
    }

}