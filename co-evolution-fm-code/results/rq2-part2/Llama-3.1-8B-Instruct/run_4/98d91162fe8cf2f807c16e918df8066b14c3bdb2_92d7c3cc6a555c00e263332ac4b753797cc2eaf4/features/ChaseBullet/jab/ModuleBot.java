package jab;

import jab.module.Gun;
import jab.module.Module;

public class ModuleBot extends Module {

    private Gun selectedGun = new ChaseBulletGun(this);

    public ModuleBot() {}
}

/* ChaseBulletGun.java */
package jab.gun;

import jab.module.Gun;

public class ChaseBulletGun extends Gun {

    private ModuleBot moduleBot;

    public ChaseBulletGun(ModuleBot moduleBot) {
        this.moduleBot = moduleBot;
    }

    public void fire() {
        // implementation for ChaseBulletGun
    }
}