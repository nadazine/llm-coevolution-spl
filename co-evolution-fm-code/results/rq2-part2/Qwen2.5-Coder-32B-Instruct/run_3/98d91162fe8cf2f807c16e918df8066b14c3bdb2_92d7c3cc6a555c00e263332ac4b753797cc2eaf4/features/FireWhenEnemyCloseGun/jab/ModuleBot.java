package jab;

import jab.gun.FireWhenEnemyCloseGun;

public class ModuleBot extends Module {
    Gun selectedGun = new FireWhenEnemyCloseGun(this);
}