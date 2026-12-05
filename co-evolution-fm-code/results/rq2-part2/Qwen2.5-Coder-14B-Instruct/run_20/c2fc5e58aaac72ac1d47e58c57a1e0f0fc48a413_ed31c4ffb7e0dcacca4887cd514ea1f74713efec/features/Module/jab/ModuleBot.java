package jab;

import jab.module.Module;

public class ModuleBot extends Module {
    Movement movement = new QuietMovement(this);
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Targeting targeting = new HeadOnTargeting(this);
    Gun gun = new MaximumPowerGun(this);
    Radar radar = new SpinningRadar(this);

    public void performActions() {
        movement.move();
        selectedSelectEnemy.select();
        targeting.target();
        gun.fire();
        radar.scan();
    }

}