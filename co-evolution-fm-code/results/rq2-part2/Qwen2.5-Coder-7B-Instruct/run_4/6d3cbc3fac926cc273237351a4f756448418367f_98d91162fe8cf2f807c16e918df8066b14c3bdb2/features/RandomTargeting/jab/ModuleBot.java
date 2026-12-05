package jab;

import jab.movement.BasicMovement;
import jab.targeting.RandomTargeting;

public class ModuleBot {
    BasicMovement movement;
    RandomTargeting targeting;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.targeting = new RandomTargeting(this);
    }
}