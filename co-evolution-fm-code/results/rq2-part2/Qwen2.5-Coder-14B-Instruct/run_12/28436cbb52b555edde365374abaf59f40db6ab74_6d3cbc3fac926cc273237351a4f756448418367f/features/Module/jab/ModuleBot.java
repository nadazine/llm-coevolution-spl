package jab;

public class ModuleBot extends Module {
    Targeting targeting;

    public ModuleBot(Targeting targeting) {
        this.targeting = targeting;
    }

    @Override
    public void run() {
        targeting.target();
        // Other bot running logic
    }
}