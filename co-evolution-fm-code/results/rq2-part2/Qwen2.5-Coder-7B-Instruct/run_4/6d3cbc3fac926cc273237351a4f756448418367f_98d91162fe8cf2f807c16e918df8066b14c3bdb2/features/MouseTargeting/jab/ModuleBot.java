package jab;

import jab.movement.BasicMovement;
import jab.targeting.MouseTargeting;

public class ModuleBot {
    BasicMovement movement;
    MouseTargeting targeting;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.targeting = new MouseTargeting(this);
    }
}