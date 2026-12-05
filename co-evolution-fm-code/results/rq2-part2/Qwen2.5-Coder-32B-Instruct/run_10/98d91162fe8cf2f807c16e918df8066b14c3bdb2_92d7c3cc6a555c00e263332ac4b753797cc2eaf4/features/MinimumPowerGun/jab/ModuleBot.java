package jab;

import jab.module.Gun;
import jab.module.Module;
import jab.gun.MinimumPowerGun;

public class ModuleBot extends Module {
    Gun selectedGun = new MinimumPowerGun(this);
}