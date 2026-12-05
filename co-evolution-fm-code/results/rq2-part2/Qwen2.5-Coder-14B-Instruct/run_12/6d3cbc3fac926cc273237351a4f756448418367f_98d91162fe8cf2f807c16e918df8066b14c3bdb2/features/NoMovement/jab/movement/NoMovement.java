package jab.movement;

import jab.ModuleBot;
import jab.module.Module;
import jab.module.Movement;

public class NoMovement extends Movement {

    public NoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement no movement
    }

}