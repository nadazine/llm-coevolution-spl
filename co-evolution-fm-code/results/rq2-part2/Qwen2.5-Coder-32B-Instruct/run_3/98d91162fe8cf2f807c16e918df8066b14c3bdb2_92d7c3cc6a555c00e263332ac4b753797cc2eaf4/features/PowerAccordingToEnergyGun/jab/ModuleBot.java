package jab;

import jab.gun.PowerAccordingToEnergyGun;

public class ModuleBot extends Module {
    Gun selectedGun = new PowerAccordingToEnergyGun(this);
}