package jab;

import jab.movement.BasicMovement;
import jab.targeting.PredictiveTargeting;

public class ModuleBot {
    BasicMovement movement;
    PredictiveTargeting targeting;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.targeting = new PredictiveTargeting(this);
    }
}