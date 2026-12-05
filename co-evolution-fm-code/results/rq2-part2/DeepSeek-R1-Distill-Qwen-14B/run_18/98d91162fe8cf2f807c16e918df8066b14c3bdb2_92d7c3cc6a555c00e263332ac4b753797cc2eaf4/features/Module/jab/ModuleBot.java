package jab;

import jab.gun.FireWhenEnemyCloseGun;
import jab.gun.DistancePowerGun;
import jab.gun.PowerAccordingToEnergyGun;
import jab.gun.PowerAccordingToEnemyEnergyGun;
import jab.gun.MinimumPowerGun;

public class ModuleBot extends Module {
    public ModuleBot() {
        gun = new FireWhenEnemyCloseGun(this);
    }
}