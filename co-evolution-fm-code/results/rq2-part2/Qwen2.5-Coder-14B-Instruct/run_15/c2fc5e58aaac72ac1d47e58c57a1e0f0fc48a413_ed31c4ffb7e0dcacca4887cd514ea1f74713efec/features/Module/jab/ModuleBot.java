package jab;

public class ModuleBot extends Module {
    Movement selectedMovement = new NoMovement(this);
    Gun selectedGun = new CeaseFireGun(this);
}