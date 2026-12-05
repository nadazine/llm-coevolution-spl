package jab.gun;

import jab.module.Module;
import jab.module.Gun;

public class CeaseFireGun extends Gun {

    public CeaseFireGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        // No fire logic
    }
}