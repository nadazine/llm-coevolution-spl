package features.PowerAccordingToEnergyGun.jab;

import features.PowerAccordingToEnergyGun.jab.gun.PowerAccordingToEnergyGun;
import features.Module/jab.Module;

public class ModuleBot extends Module {
    Gun gun = new PowerAccordingToEnergyGun(this);
}