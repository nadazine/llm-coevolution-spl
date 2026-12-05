package jab;

import jab.movement.NoMovement;
import jab.gun.CeaseFireGun;
import jab.selectEnemy.StrongestSelectEnemy;

public class ModuleBot extends Module {
    Movement selectedMovement = new NoMovement(this);
    Gun selectedGun = new CeaseFireGun(this);
    SelectEnemy selectedSelectEnemy = new StrongestSelectEnemy(this);
}