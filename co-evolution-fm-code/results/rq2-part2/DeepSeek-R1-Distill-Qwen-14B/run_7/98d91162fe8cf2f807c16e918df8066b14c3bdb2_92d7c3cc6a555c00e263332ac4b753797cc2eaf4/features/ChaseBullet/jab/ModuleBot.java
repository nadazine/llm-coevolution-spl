package jab;

import jab.gun.ChaseBullet;

public class ModuleBot extends Module {
    public ModuleBot() {
        gun = new ChaseBullet(this);
    }
}
    public void startChase() {
        gun.startChase();
    }
}