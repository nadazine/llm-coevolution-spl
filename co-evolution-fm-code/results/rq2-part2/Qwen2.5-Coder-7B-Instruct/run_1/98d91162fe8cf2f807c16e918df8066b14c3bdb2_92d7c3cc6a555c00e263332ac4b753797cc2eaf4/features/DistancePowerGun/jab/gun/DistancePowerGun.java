package jab.gun;

import jab.module.Module;
import jab.module.Gun;

public class DistancePowerGun implements Gun {
    private Module bot;

    public DistancePowerGun(Module bot) {
        this.bot = bot;
    }

    @Override
    public void fire() {
        // Implement logic to adjust power based on distance
    }
}