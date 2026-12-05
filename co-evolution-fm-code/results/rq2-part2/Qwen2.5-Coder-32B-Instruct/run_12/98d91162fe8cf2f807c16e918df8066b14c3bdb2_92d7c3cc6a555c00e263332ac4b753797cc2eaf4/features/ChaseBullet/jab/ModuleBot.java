package jab;

import jab.gun.ChaseBullet;
import jab.module.Module;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        this.gun = new ChaseBullet(this);
    }
}