package jab.gun;

import jab.module.Module;
import jab.module.Gun;

public class NoFireGun extends Gun {

    public NoFireGun(Module bot) {
        super(bot);
    }

    public void fire() {
        // Does not fire
    }
}