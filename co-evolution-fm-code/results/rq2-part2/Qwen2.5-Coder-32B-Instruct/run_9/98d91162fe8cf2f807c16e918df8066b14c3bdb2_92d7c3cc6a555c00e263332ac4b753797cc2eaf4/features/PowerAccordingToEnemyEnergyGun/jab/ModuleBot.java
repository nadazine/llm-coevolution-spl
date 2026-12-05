package jab;

public class ModuleBot extends Module {
    jab.gun.Gun gun = new jab.gun.PowerAccordingToEnemyEnergyGun(this);
}