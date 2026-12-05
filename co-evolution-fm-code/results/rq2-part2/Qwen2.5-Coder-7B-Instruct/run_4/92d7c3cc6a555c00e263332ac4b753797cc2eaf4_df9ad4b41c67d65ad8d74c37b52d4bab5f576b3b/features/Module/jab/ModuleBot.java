package jab;

import jab.module.BulletInfo;
import jab.module.BulletInfoEnemy;
import jab.module.Gun;
import jab.module.Module;
import jab.module.Movement;
import jab.module.Part;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Special;
import jab.module.Targeting;
import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends Module {
    private Targeting selectedTargeting = new GuessFactorTargeting(this);

    // Other methods remain unchanged
}