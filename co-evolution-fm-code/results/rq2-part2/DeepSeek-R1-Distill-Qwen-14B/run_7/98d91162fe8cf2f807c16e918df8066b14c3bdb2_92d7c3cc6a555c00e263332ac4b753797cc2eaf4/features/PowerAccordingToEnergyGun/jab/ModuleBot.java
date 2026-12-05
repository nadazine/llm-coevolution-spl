package jab;

import jab.gun.PowerAccordingToEnergyGun;

public class ModuleBot extends Module {
    public ModuleBot() {
        gun = new PowerAccordingToEnergyGun(this);
    }
}