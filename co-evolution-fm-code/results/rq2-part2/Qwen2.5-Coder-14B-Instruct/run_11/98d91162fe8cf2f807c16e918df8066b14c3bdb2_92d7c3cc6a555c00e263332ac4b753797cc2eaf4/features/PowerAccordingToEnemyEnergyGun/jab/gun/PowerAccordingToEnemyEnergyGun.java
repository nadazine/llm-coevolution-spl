package jab.gun;

import jab.ModuleBot;
import jab.module.Gun;
import jab.module.BotInfo;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(ModuleBot bot) {
        super(bot);
    }

    @Override
    public boolean fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            bot.setGunPower(Math.max(0.1, enemy.energy / 5.0));
            bot.fireGun();
            return true;
        }
        return false;
    }

}