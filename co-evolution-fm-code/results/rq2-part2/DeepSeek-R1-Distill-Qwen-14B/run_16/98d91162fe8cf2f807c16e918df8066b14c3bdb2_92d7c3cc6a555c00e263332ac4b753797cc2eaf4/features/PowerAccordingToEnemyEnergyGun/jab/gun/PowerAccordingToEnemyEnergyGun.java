package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        // Implementation for PowerAccordingToEnemyEnergyGun
        // Fire power based on enemy's energy
        // For brevity, placeholder code is shown here
        if (bot.closestEnemy != null && bot.closestEnemy.energy > 50) {
            bot.fireBullet(360);
        }
    }

}