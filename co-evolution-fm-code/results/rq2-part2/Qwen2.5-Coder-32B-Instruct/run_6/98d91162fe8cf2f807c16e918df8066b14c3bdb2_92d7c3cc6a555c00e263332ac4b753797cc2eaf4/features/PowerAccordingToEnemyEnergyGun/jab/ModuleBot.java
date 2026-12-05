package jab;

public class ModuleBot extends Module {
    jab.module.Gun selectedGun = new jab.gun.PowerAccordingToEnemyEnergyGun(this);
}