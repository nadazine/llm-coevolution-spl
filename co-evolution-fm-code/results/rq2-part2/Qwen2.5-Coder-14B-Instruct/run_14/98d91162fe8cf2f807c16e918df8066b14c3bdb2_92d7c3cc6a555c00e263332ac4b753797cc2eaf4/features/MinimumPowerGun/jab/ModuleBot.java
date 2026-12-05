package features.MinimumPowerGun.jab;

import features.MinimumPowerGun.jab.gun.MinimumPowerGun;
import features.Module/jab.Module;

public class ModuleBot extends Module {
    Gun gun = new MinimumPowerGun(this);
}