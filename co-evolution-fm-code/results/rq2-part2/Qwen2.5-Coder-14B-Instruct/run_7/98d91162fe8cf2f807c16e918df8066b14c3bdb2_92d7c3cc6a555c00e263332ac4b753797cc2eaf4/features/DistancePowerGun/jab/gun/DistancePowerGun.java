package jab.gun;

import jab.module.BotInfo;
import jab.ModuleBot;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(ModuleBot bot) {
        super(bot);
    }

    @Override
    public void shoot() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double power = Math.min(3, Math.max(0.1, bot.distance / 100));
            bot.fireBullet(power);
        }
    }

}