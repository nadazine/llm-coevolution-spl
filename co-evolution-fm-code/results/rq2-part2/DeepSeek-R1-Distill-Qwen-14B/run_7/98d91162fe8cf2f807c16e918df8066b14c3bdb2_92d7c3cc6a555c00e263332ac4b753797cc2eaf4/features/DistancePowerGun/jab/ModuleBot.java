package jab;

import jab.gun.DistancePowerGun;

public class ModuleBot extends Module {
    public ModuleBot() {
        gun = new DistancePowerGun(this);
    }
}