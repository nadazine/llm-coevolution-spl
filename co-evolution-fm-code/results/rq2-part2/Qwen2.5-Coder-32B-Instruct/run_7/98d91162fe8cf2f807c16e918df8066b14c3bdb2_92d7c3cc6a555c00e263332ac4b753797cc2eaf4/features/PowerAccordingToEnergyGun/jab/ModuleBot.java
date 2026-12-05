package jab;

import jab.module.Gun;
import jab.module.Movement;
import jab.module.Part;
import jab.module.Radar;
import jab.module.Targeting;
import jab.gun.PowerAccordingToEnergyGun;

public class ModuleBot extends Module {

    Gun gun = new PowerAccordingToEnergyGun(this);

    public ModuleBot() {
        super();
    }
}