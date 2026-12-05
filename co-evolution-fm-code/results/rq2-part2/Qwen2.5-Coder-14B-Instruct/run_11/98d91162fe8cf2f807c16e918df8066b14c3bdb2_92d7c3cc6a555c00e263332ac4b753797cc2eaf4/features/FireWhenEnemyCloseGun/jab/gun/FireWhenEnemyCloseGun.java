package jab.gun;

import jab.ModuleBot;
import jab.module.Gun;
import jab.module.BotInfo;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(ModuleBot bot) {
        super(bot);
    }

    @Override
    public boolean fire() {
        BotInfo enemy = bot.enemy;
        if (enemy != null && enemy.distance < 50) {
            bot.fireGun();
            return true;
        }
        return false;
    }

}