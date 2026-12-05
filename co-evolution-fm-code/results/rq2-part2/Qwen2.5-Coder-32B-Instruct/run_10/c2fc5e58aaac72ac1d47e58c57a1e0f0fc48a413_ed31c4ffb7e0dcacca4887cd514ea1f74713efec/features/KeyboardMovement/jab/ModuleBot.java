package jab;

import jab.module.Movement;
import jab.module.Gun;
import jab.module.Radar;
import jab.module.Targeting;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    Movement selectedMovement = new KeyboardMovement(this);
    Gun selectedGun = new CeaseFireGun(this);
    Radar selectedRadar = new SpinningRadar(this);
    Targeting selectedTargeting = new HeadOnTargeting(this);
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
}