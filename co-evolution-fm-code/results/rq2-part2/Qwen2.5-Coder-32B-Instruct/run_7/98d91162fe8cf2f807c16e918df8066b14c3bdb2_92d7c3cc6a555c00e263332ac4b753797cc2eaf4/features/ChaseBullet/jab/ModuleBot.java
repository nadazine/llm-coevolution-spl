package jab;

import jab.module.Gun;
import jab.module.Movement;
import jab.module.Part;
import jab.module.Radar;
import jab.module.Targeting;
import jab.gun.ChaseBullet;

public class ModuleBot extends Module {

    Gun gun = new ChaseBullet(this);

    public ModuleBot() {
        super();
    }
}