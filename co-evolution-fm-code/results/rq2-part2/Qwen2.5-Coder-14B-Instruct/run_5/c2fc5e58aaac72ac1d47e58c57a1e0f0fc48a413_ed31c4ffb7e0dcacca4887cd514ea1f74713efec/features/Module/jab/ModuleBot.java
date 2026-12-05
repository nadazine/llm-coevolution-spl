package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Movement movementStrategy = new NoMovement(this);
    Gun gunStrategy = new CeaseFireGun(this);
}