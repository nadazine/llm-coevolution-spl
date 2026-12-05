package jab;

import jab.module.Module;
import jab.module.Gun;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Targeting;

public class ModuleBot extends Module {

    public ModuleBot() {
        radar = new SpinningRadar(this);
        targeting = new HeadOnTargeting(this);
        movement = new NoMovement(this);
        selectEnemy = new StrongestSelectEnemy(this);
        gun = new MaximumPowerGun(this);
    }

}