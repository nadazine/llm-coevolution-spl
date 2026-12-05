package jab;

import jab.module.Gun;
import jab.module.Module;

public class ModuleBot extends Module {

    private Gun selectedGun = new FireWhenEnemyCloseGun(this);

    public ModuleBot() {}
}

/* FireWhenEnemyCloseGun.java */
package jab.gun;

import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {

    private ModuleBot moduleBot;

    public FireWhenEnemyCloseGun(ModuleBot moduleBot) {
        this.moduleBot = moduleBot;
    }

    public void fire() {
        // implementation for FireWhenEnemyCloseGun
    }
}