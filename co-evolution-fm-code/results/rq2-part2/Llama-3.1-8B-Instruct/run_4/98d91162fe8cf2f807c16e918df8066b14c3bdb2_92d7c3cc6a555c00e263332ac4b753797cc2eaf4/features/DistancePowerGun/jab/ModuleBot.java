package jab;

import jab.module.Gun;
import jab.module.Module;

public class ModuleBot extends Module {

    private Gun selectedGun = new DistancePowerGun(this);

    public ModuleBot() {}
}

/* DistancePowerGun.java */
package jab.gun;

import jab.module.Gun;

public class DistancePowerGun extends Gun {

    private ModuleBot moduleBot;

    public DistancePowerGun(ModuleBot moduleBot) {
        this.moduleBot = moduleBot;
    }

    public void fire() {
        // implementation for DistancePowerGun
    }
}