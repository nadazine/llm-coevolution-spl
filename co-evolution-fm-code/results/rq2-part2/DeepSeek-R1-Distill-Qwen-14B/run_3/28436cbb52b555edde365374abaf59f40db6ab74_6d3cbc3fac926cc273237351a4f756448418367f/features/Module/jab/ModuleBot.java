package jab;

public class ModuleBot extends Module {
    public ModuleBot() {
        targeting = new CircularTargeting(this);
        // Other initializations...
    }
}