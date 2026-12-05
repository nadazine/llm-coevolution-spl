package jab;

import noMovement.NoMovement;
import guns.StandardGun;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Movement movement = new NoMovement();
    Gun gun = new CeaseFireGun();
}