package jab;

public class ModuleBot extends Module {
    public ModuleBot() {
        super();
    }

    @Override
    public void run() {
        targeting = new CircularTargeting(this);
        // Additional run logic
    }
}