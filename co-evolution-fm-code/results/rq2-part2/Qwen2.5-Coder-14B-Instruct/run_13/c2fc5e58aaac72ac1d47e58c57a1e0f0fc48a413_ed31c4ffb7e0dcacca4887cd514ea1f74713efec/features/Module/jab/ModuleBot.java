package jab;

import jab.module.Module;

public class ModuleBot extends Module {
    Movement movement = new NoMovement(); // Updated to use NoMovement
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Gun gun = new NoFireGun(); // Updated to use CeaseFireGun
}