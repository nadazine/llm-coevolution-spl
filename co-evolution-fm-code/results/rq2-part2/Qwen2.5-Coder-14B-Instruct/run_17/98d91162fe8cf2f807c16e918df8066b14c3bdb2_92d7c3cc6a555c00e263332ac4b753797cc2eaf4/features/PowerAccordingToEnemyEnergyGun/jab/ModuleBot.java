package jab;

import jab.module.Module;
import jab.gun.PowerAccordingToEnemyEnergyGun;

public class ModuleBot extends Module {
 Gun gun = new PowerAccordingToEnemyEnergyGun(this);
}