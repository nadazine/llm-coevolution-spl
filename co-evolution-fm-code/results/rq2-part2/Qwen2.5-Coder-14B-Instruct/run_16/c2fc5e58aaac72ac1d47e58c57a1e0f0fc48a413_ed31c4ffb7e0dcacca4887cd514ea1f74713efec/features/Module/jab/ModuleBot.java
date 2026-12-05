package jab;

import jab.module.Module;
import jab.module.NoMovement;
import jab.module.KeyboardMovement;
import jab.module.CeaseFireGun;
import jab.module.MouseClickGun;
import jab.module.MaximumPowerGun;
import jab.module.StrongestSelectEnemy;
import jab.module.ClosestSelectEnemy;
import jab.module.WeakestSelectEnemy;
import jab.module.SpinningRadar;
import jab.module.MouseRadar;
import jab.module.LinearTargeting;
import jab.module.HeadOnTargeting;
import jab.module.MouseTargeting;

public class ModuleBot extends Module {
    Movement movement = new KeyboardMovement(this);
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Gun selectedGun = new MaximumPowerGun(this);
    Radar selectedRadar = new SpinningRadar(this);
    Targeting selectedTargeting = new LinearTargeting(this);

    // Additional methods and logic
}