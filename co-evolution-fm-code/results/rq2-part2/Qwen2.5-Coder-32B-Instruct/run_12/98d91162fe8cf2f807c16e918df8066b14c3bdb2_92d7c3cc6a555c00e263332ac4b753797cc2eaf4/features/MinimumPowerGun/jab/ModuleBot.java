package jab;

import jab.gun.MinimumPowerGun;
import jab.module.Module;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        this.gun = new MinimumPowerGun(this);
    }
}