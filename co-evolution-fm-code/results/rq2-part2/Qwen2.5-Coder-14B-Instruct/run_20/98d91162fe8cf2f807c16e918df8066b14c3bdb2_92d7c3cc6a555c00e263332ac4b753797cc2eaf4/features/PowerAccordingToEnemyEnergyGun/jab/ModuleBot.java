package jab;

import jab.gun.PowerAccordingToEnemyEnergyGun;

public class ModuleBot extends Module {
    Gun gun = new PowerAccordingToEnemyEnergyGun(this);
}