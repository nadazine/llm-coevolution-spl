package jab;

import jab.module.Module;
import jab.gun.FireWhenEnemyCloseGun;

public class ModuleBot extends Module {
 Gun gun = new FireWhenEnemyCloseGun(this);
}