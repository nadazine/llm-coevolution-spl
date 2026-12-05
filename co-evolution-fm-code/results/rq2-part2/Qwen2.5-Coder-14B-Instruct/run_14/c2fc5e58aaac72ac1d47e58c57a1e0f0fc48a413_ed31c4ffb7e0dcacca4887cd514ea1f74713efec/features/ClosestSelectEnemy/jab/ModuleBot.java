package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Movement movement = new NoMovement(this);
    Gun gun = new CeaseFireGun(this);
}