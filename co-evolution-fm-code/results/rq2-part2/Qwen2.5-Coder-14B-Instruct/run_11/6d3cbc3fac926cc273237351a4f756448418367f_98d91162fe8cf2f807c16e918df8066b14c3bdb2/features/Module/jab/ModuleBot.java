package jab;

public class ModuleBot extends Module {
    Movement selectedMovement;

    public ModuleBot() {
        // Initialization logic
    }

    public void selectMovement(Movement movement) {
        this.selectedMovement = movement;
    }

    public void move() {
        if (selectedMovement != null) {
            selectedMovement.move();
        }
    }
}