package features.PowerAccordingToEnemyEnergyGun.jab;

import features.PowerAccordingToEnemyEnergyGun.jab.gun.PowerAccordingToEnemyEnergyGun;
import features.Module/jab.Module;

public class ModuleBot extends Module {
    Gun gun = new PowerAccordingToEnemyEnergyGun(this);
}