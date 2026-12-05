package jab;

import jab.movement.BasicMovement;
import jab.gun.MaximumPowerGun;

public class ModuleBot {
    BasicMovement movement;
    MaximumPowerGun gun;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.gun = new MaximumPowerGun(this);
    }
}