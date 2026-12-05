package jab;

import jab.movement.BasicMovement;
import jab.movement.NoMovement;

public class ModuleBot {
    BasicMovement movement;
    NoMovement movement;

    public ModuleBot() {
        this.movement = new BasicMovement(this);
        this.movement = new NoMovement(this);
    }
}