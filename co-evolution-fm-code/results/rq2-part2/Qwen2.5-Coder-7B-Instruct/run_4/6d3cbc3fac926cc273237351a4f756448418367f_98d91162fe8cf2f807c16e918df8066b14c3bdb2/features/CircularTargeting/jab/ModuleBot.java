package jab;

import jab.movement.BasicMovement;
import jab.targeting.CircularTargeting;

public class ModuleBot {
    BasicMovement movement;
    CircularTargeting targeting;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.targeting = new CircularTargeting(this);
    }
}