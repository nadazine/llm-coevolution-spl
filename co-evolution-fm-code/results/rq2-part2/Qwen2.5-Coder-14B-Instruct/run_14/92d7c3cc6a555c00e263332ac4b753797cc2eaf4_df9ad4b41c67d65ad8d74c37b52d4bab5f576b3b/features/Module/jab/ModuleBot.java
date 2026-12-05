package jab;

import jab.module.Module;
import jab.selectEnemy.LastScannedSelectEnemy;
import jab.targeting.AngularTargeting;
import jab.movement.NoMovement;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
    Movement selectedMovement = new NoMovement(this);
    Targeting selectedTargeting = new AngularTargeting(this);

}