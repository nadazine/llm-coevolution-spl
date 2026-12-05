package jab;

import jab.movement.*;

public class ModuleBot extends Module {
    Movement selectedMovement = new NoMovement();

    public ModuleBot() {
        // Constructor logic
    }

    public void setMovement(Movement movement) {
        this.selectedMovement = movement;
    }

    public void move() {
        selectedMovement.move();
    }
}