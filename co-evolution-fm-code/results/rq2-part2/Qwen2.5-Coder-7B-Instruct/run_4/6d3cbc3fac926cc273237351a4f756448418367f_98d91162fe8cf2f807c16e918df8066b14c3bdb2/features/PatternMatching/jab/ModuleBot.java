package jab;

import jab.movement.BasicMovement;
import jab.targeting.PatternMatching;

public class ModuleBot {
    BasicMovement movement;
    PatternMatching targeting;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.targeting = new PatternMatching(this);
    }
}