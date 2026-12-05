package jab;

import jab.module.NoMovement;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Movement movement = new NoMovement();
}