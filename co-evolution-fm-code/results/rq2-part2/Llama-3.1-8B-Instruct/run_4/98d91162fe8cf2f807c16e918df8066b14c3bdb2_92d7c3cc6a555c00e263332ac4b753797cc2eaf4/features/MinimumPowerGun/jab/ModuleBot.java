package jab;

import jab.module.Gun;
import jab.module.Module;

public class ModuleBot extends Module {

    private Gun selectedGun = new MinimumPowerGun(this);

    public ModuleBot() {}
}

/* MinimumPowerGun.java */
package jab.gun;

import jab.module.Gun;

public class MinimumPowerGun extends Gun {

    private ModuleBot moduleBot;

    public MinimumPowerGun(ModuleBot moduleBot) {
        this.moduleBot = moduleBot;
    }

    public void fire() {
        // implementation for MinimumPowerGun
    }
}