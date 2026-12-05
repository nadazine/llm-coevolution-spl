package jab;

import jab.gun.FireWhenEnemyCloseGun;

public class ModuleBot extends Module {
    public ModuleBot() {
        gun = new FireWhenEnemyCloseGun(this);
    }
}