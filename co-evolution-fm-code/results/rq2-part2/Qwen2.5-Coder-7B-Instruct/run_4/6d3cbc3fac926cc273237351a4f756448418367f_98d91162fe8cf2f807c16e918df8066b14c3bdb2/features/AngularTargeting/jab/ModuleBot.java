package jab;

import jab.movement.BasicMovement;
import jab.targeting.AngularTargeting;

public class ModuleBot {
    BasicMovement movement;
    AngularTargeting targeting;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.targeting = new AngularTargeting(this);
    }
}