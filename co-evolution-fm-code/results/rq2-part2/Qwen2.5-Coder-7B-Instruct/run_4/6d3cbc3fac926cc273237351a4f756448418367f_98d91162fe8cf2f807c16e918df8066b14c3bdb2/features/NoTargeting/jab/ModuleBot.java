package jab;

import jab.movement.BasicMovement;
import jab.targeting.NoTargeting;

public class ModuleBot {
    BasicMovement movement;
    NoTargeting targeting;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.targeting = new NoTargeting(this);
    }
}