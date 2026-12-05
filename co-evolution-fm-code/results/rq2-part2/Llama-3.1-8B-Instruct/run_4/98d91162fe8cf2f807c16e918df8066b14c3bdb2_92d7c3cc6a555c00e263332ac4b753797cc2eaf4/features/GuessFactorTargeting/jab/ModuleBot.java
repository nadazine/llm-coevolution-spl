package jab;

import jab.module.Gun;
import jab.module.Module;

public class ModuleBot extends Module {

    private Gun selectedGun = new GuessFactorTargetingGun(this);

    public ModuleBot() {}
}

/* GuessFactorTargetingGun.java */
package jab.gun;

import jab.module.Gun;

public class GuessFactorTargetingGun extends Gun {

    private ModuleBot moduleBot;

    public GuessFactorTargetingGun(ModuleBot moduleBot) {
        this.moduleBot = moduleBot;
    }

    public void fire() {
        // implementation for GuessFactorTargetingGun
    }
}