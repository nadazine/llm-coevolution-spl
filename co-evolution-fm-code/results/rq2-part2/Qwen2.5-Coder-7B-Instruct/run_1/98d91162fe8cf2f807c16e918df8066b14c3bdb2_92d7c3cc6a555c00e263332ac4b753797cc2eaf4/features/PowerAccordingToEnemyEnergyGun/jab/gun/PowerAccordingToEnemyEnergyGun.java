package jab.gun;

import jab.module.Module;
import jab.module.Gun;

public class PowerAccordingToEnemyEnergyGun implements Gun {
    private Module bot;

    public PowerAccordingToEnemyEnergyGun(Module bot) {
        this.bot = bot;
    }

    @Override
    public void fire() {
        // Implement logic to adjust power according to target's energy
    }
}