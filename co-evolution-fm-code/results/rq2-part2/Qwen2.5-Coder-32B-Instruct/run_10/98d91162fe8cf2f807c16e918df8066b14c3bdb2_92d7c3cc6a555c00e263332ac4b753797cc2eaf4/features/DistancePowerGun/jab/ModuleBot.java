package jab;

import jab.module.Gun;
import jab.module.Module;
import jab.gun.DistancePowerGun;

public class ModuleBot extends Module {
    Gun selectedGun = new DistancePowerGun(this);
}