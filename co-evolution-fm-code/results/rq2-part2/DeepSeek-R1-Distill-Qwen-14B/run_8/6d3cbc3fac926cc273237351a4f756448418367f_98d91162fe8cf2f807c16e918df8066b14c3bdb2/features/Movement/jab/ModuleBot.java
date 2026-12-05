package jab;

public class ModuleBot extends Module {
    Movement movement;

    public ModuleBot() {
        movement = new KeyboardMovement(this);
    }
}