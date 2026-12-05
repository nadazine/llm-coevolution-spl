package jab;

import jab.gun.DistancePowerGun;
import jab.module.Module;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        this.gun = new DistancePowerGun(this);
    }
}