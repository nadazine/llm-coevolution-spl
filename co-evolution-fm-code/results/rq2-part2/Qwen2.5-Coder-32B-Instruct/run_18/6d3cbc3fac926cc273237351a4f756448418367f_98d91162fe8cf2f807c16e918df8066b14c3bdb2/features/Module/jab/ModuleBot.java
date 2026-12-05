package jab;
import jab.module.Movement;
public class ModuleBot extends Module {
    public ModuleBot() {
        // Initialize Movement
        setMovement(new BasicWallsMovement(this)); // Example
    }
    private void setMovement(Movement movement) {
        // Set the movement strategy
        super.movement = movement;
    }
}