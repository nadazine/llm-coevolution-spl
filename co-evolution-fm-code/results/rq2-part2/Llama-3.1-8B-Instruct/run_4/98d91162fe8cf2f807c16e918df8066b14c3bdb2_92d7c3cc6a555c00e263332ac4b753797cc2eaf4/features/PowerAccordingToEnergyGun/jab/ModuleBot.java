package jab;

import jab.module.Gun;
import jab.module.Module;

public class ModuleBot extends Module {

    private Gun selectedGun = new PowerAccordingToEnergyGun(this);

    public ModuleBot() {}
}

/* PowerAccordingToEnergyGun.java */
package jab.gun;

import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {

    private ModuleBot moduleBot;

    public PowerAccordingToEnergyGun(ModuleBot moduleBot) {
        this.moduleBot = moduleBot;
    }

    public void fire() {
        // implementation for PowerAccordingToEnergyGun
    }
}