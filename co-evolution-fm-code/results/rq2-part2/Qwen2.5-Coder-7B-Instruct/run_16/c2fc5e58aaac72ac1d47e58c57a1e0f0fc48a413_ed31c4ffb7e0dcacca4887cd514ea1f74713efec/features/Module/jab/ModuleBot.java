package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Movement selectedMovement = new NoMovement();
    Gun selectedGun = new CeaseFireGun();
}