package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        // Implementation for DistancePowerGun
        // Adjust power based on distance to enemy
        // For brevity, placeholder code is shown here
        if (bot.closestEnemy != null) {
            double distance = bot.distanceToEnemy;
            bot.fireBullet((int) (100 * (1 - distance / 100)));
        }
    }

}