package jab;

import jab.module.Gun;
import jab.module.Movement;
import jab.module.Part;
import jab.module.Radar;
import jab.module.Targeting;
import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends Module {

    Targeting targeting = new GuessFactorTargeting(this);

    public ModuleBot() {
        super();
    }
}