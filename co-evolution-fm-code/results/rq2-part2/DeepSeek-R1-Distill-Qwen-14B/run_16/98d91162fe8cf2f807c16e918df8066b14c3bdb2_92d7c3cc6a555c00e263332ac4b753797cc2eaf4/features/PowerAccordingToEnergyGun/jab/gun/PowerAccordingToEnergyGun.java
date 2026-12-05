package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        // Implementation for PowerAccordingToEnergyGun
        // Fire power based on bot's remaining energy
        // For brevity, placeholder code is shown here
        if (bot.energy > 50) {
            bot.fireBullet(360);
        }
    }

}