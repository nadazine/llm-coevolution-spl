package jab;

public class ModuleBot extends Module {
    public ModuleBot() {
        super();
    }

    @Override
    public void run() {
        targeting = new AngularTargeting(this);
        // Additional run logic
    }
}