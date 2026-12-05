package features.FireWhenEnemyCloseGun.jab;

import features.FireWhenEnemyCloseGun.jab.gun.FireWhenEnemyCloseGun;
import features.Module/jab.Module;

public class ModuleBot extends Module {
    Gun gun = new FireWhenEnemyCloseGun(this);
}