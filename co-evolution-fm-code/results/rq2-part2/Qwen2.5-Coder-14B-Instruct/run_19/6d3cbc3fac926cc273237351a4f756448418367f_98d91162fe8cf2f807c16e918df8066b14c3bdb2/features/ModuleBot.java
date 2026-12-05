package jab;

import jab.movement.Movement;

public class ModuleBot extends Module {
    Movement movement;

    public ModuleBot(Movement movement) {
        this.movement = movement;
    }
}