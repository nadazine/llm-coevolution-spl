package jab;

import jab.gun.PowerAccordingToEnemyEnergyGun;
import jab.module.Module;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        this.gun = new PowerAccordingToEnemyEnergyGun(this);
    }
}