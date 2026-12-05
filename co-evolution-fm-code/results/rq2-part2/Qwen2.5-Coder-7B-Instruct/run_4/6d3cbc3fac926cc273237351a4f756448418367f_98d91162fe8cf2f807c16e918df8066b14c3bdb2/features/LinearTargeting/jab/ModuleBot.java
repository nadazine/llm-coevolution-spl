package jab;

import jab.movement.BasicMovement;
import jab.targeting.LinearTargeting;

public class ModuleBot {
    BasicMovement movement;
    LinearTargeting targeting;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.targeting = new LinearTargeting(this);
    }
}