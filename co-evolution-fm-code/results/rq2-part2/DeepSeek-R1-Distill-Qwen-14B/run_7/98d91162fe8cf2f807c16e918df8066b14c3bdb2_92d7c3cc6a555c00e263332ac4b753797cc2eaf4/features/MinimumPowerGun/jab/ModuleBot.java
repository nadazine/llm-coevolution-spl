package jab;

import jab.gun.MinimumPowerGun;

public class ModuleBot extends Module {
    public ModuleBot() {
        gun = new MinimumPowerGun(this);
    }
}