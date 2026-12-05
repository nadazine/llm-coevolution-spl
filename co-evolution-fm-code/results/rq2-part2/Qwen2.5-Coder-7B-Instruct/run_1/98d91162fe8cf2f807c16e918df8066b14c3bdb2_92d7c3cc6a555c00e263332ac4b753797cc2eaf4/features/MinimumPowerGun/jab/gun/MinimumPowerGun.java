package jab.gun;

import jab.module.Module;
import jab.module.Gun;

public class MinimumPowerGun implements Gun {
    private Module bot;

    public MinimumPowerGun(Module bot) {
        this.bot = bot;
    }

    @Override
    public void fire() {
        // Implement logic to limit minimum power
    }
}