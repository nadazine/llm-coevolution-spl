package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(Module bot) {
        super(bot);
    }

    @Override
    public void fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double power = Math.min(3, 400 / enemy.distance); // Calculate power based on distance
            bot.setFire(power);
        }
    }
}