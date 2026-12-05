package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;

public class PowerAccordingToEnemyEnergyGun extends Gun {
    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        BotInfo enemy = bot.enemy;
        // Implement power based on enemy's energy
    }
}