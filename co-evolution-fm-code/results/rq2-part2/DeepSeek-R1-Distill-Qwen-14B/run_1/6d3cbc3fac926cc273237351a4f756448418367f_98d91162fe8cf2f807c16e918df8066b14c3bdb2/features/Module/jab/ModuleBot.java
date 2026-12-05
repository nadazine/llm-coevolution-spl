package jab;

public class ModuleBot extends Module {
    // Instance variables
    protected Movement movement;
    // Other variables...

    public ModuleBot() {
        // Initialization
        this.movement = new NoMovement(this);
        // Additional initializations
    }