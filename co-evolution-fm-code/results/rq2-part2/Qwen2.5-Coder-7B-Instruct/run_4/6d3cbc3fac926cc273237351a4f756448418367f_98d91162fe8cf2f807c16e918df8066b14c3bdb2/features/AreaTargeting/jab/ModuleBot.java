package jab;

import jab.movement.BasicMovement;
import jab.targeting.AreaTargeting;

public class ModuleBot {
    BasicMovement movement;
    AreaTargeting targeting;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.targeting = new AreaTargeting(this);
    }
}