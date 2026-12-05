package jab;

import jab.module.Module;
import jab.gun.PowerAccordingToEnergyGun;

public class ModuleBot extends Module {
 Gun gun = new PowerAccordingToEnergyGun(this);
}