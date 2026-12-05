package jab;

public class ModuleBot extends Module {
    public ModuleBot() {
        super();
    }

    @Override
    public void run() {
        targeting = new BulletShielding(this);
        // Additional run logic
    }
}