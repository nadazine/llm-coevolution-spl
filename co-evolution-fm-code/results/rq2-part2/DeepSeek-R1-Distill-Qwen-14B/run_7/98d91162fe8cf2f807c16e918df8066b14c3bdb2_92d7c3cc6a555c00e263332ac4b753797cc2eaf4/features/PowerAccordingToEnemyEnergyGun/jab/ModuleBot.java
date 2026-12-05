package jab;

import jab.gun.PowerAccordingToEnemyEnergyGun;

public class ModuleBot extends Module {
    public ModuleBot() {
        gun = new PowerAccordingToEnemyEnergyGun(this);
    }
}