package jab;

public class ModuleBot extends Module {
    public ModuleBot() {
        // Initialize with default movement
        selectedMovement = new NoMovement(this);
    }
}