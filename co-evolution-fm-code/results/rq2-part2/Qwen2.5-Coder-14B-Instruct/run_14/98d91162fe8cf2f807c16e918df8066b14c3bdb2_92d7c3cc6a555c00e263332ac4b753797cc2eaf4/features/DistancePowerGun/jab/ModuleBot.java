package features.DistancePowerGun.jab;

import features.DistancePowerGun.jab.gun.DistancePowerGun;
import features.Module/jab.Module;

public class ModuleBot extends Module {
    Gun gun = new DistancePowerGun(this);
}