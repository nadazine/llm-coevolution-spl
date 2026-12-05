package jab;

public class ModuleBot extends Module {
    public ModuleBot() {
        radar = new SpinningRadar(this);
        targeting = new HeadOnTargeting(this);
        movement = new NoMovement(this);
        gun = new CeaseFireGun(this);
        selectEnemy = new Module(this);
    }
}