package jab;

import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    private Movement movement;

    public ModuleBot(Movement movement) {
        this.movement = movement;
    }

    public void move() {
        movement.move();
    }
}