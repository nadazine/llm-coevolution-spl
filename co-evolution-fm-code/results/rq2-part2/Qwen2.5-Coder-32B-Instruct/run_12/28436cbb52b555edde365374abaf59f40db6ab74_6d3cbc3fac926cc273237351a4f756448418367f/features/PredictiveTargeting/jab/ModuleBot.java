package jab;

public class ModuleBot extends Module {
    public ModuleBot() {
        super();
    }

    @Override
    public void run() {
        targeting = new PredictiveTargeting(this);
        // Additional run logic
    }
}