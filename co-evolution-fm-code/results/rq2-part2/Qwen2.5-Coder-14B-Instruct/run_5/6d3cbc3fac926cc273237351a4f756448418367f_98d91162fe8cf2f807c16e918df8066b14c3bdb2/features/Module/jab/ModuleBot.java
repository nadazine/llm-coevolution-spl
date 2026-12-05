package jab;

import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {

    Movement movement = null;

    public ModuleBot() {
        // Initialize movement based on the selected feature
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