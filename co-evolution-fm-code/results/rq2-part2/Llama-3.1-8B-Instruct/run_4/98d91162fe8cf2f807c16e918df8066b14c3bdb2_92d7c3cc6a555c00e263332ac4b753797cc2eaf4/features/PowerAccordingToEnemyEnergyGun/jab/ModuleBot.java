package jab;

import jab.module.Gun;
import jab.module.Module;

public class ModuleBot extends Module {

    private Gun selectedGun = new PowerAccordingToEnemyEnergyGun(this);

    public ModuleBot() {}
}

/* PowerAccordingToEnemyEnergyGun.java */
package jab.gun;

import jab.module.Gun;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    private ModuleBot moduleBot;

    public PowerAccordingToEnemyEnergyGun(ModuleBot moduleBot) {
        this.moduleBot = moduleBot;
    }

    public void fire() {
        // implementation for PowerAccordingToEnemyEnergyGun
    }
}