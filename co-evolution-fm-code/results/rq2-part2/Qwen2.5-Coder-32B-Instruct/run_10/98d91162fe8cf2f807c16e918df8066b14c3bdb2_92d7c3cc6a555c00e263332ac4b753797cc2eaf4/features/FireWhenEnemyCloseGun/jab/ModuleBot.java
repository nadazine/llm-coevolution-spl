package jab;

import jab.module.Gun;
import jab.module.Module;
import jab.gun.FireWhenEnemyCloseGun;

public class ModuleBot extends Module {
    Gun selectedGun = new FireWhenEnemyCloseGun(this);
}