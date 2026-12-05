package jab;

import jab.gun.FireWhenEnemyCloseGun;
import jab.module.Module;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        this.gun = new FireWhenEnemyCloseGun(this);
    }
}