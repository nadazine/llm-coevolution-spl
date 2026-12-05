package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class DistancePowerGun extends Gun {
    public DistancePowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        if (bot.bulletsAvailable > 0) {
            double distance = bot.botInfo.opponentDistance;
            bot.firingPower = Math.min(1.0, Math.max(0.0, distance / 100.0));
            bot.bulletsAvailable--;
            bot.firing = true;
        }
    }
}