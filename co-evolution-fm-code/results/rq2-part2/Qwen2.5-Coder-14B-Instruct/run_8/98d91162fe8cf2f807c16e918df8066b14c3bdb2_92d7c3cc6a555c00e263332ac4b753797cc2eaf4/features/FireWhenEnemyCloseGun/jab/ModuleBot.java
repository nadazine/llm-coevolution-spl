package jab;

import jab.gun.FireWhenEnemyCloseGun;

public class ModuleBot extends Module {
    Gun gun = new FireWhenEnemyCloseGun(this);
}