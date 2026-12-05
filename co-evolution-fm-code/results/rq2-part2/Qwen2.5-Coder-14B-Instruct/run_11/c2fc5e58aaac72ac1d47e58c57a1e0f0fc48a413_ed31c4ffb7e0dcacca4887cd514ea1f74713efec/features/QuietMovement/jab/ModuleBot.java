package jab;

import jab.module.QuietMovement;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Movement movement = new QuietMovement();
}