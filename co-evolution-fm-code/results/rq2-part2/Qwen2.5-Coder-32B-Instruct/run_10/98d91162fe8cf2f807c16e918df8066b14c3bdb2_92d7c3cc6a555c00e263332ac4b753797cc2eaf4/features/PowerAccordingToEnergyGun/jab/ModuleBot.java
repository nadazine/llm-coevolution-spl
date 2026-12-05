package jab;

import jab.module.Gun;
import jab.module.Module;
import jab.gun.PowerAccordingToEnergyGun;

public class ModuleBot extends Module {
    Gun selectedGun = new PowerAccordingToEnergyGun(this);
}