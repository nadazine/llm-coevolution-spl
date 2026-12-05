package jab;

import jab.module.Gun;
import jab.module.Movement;
import jab.module.Part;
import jab.module.Radar;
import jab.module.Targeting;
import jab.gun.FireWhenEnemyCloseGun;

public class ModuleBot extends Module {

    Gun gun = new FireWhenEnemyCloseGun(this);

    public ModuleBot() {
        super();
    }
}