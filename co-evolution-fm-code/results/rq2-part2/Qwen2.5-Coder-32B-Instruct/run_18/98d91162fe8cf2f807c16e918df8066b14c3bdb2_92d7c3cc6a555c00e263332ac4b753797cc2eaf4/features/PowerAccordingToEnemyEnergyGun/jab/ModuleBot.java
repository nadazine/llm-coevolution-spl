package jab;

public class ModuleBot extends Module {
    jab.gun.Gun selectedGun = new jab.gun.PowerAccordingToEnemyEnergyGun(this);
}