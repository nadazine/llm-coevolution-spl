package jab.gun;

import jab.module.Module;
import jab.module.Gun;

public class PowerAccordingToEnergyGun implements Gun {
    private Module bot;

    public PowerAccordingToEnergyGun(Module bot) {
        this.bot = bot;
    }

    @Override
    public void fire() {
        // Implement logic to adjust power according to bot's energy
    }
}