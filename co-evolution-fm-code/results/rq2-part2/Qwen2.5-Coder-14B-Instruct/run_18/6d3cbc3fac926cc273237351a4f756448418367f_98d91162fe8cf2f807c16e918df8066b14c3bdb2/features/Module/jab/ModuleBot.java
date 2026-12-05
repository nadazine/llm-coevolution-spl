package jab;

import jab.movement.*;
import jab.module.Module;

public class ModuleBot extends Module {

    Movement movement;

    public ModuleBot(Movement movement) {
        this.movement = movement;
    }

    public void move() {
        movement.move();
    }
}