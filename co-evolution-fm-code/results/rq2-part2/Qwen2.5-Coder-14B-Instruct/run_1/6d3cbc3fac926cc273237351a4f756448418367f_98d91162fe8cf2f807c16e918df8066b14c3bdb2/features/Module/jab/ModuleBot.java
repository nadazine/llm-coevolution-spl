package jab;

public class ModuleBot extends Module {

    Movement movement;

    public ModuleBot() {
        super();
        // Constructor logic to select default or configured movement
    }

    public void moveBot() {
        if (movement != null) {
            movement.move();
        }
    }

    // Other existing methods and fields
}