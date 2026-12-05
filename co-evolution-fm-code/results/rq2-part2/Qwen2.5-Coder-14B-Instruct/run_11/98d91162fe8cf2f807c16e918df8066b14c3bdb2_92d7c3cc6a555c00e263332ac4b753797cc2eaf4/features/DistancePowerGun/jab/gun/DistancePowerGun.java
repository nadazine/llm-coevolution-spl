package jab.gun;

import jab.ModuleBot;
import jab.module.Gun;
import jab.module.BotInfo;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(ModuleBot bot) {
        super(bot);
    }

    @Override
    public boolean fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            bot.setGunPower(Math.max(0.1, 200.0 / (enemy.distance + 1)));
            bot.fireGun();
            return true;
        }
        return false;
    }

}