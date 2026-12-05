package jab;

public class ModuleBot extends Module {
    Movement movement;

    public ModuleBot() {
        super();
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