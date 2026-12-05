package jab.gun;

import jab.module.Module;
import jab.module.Gun;

public class CeaseFireGun extends Gun {

    public CeaseFireGun(Module bot) {
        super(bot);
    }

    public void fire() {
        // Does nothing to prevent firing
    }
}