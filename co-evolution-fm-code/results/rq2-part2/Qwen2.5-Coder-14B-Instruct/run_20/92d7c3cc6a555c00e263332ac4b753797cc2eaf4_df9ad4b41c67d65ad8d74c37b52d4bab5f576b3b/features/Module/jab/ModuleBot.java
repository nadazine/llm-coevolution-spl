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

public class ModuleBot extends Module {
    Targeting targeting;
    Movement movement;
    Gun gun;
    Radar radar;
    SelectEnemy selectEnemy;
    Special special;

    public ModuleBot() {
        // Initialize features based on the new feature model
        targeting = new GuessFactorTargeting(this);
        movement = new PerpendicularMovement(this);
        gun = new MaximumPowerGun(this);
        radar = new SpinningRadar(this);
        selectEnemy = new StrongestSelectEnemy(this);
        special = new NoSpecial(this);
    }

    // Other methods and logic can remain unchanged
}