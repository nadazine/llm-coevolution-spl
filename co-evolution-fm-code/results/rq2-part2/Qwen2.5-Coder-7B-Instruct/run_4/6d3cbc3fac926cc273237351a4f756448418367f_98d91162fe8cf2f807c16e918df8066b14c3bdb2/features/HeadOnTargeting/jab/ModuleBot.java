package jab;

import jab.movement.BasicMovement;
import jab.targeting.HeadOnTargeting;

public class ModuleBot {
    BasicMovement movement;
    HeadOnTargeting targeting;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.targeting = new HeadOnTargeting(this);
    }
}