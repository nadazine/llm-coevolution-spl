package jab;

import jab.module.Movement;
import jab.movement.NoMovement;
import jab.movement.KeyboardMovement;

public class ModuleBot extends Module {

    // Initialize the Movement strategy
    private Movement movement;

    public ModuleBot() {
        // Default strategy
        movement = new NoMovement(this);
    }

    public void setMovement(Movement movement) {
        this.movement = movement;
    }

    public void move() {
        if (movement != null) {
            movement.move();
        }
    }
}