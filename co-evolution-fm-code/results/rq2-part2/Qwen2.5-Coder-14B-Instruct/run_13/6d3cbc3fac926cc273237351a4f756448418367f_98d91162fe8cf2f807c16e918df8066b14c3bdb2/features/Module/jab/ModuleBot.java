package jab;

import jab.module.Module;
import jab.movement.Movement;

public class ModuleBot extends Module {

    private Movement selectedMovement;

    public ModuleBot() {
        // Initialize the bot
    }

    public void setMovement(Movement movement) {
        this.selectedMovement = movement;
    }

    public void move() {
        if (selectedMovement != null) {
            selectedMovement.move();
        }
    }

}