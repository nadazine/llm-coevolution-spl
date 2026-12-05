package jab;

import jab.gun.PowerAccordingToEnemyEnergyGun;

public class ModuleBot extends Module {
    Gun selectedGun = new PowerAccordingToEnemyEnergyGun(this);
}