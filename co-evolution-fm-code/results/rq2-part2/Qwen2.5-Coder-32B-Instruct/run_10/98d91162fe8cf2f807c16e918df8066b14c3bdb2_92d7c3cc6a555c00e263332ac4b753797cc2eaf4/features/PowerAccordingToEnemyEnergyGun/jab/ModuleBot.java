package jab;

import jab.module.Gun;
import jab.module.Module;
import jab.gun.PowerAccordingToEnemyEnergyGun;

public class ModuleBot extends Module {
    Gun selectedGun = new PowerAccordingToEnemyEnergyGun(this);
}