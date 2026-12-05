package jab;

import jab.gun.PowerAccordingToEnergyGun;
import jab.module.Module;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        this.gun = new PowerAccordingToEnergyGun(this);
    }
}