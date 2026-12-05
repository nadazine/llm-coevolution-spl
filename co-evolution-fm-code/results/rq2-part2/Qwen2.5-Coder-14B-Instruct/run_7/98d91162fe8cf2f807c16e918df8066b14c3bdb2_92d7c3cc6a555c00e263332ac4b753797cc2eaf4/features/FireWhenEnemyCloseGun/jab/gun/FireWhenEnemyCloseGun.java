package jab.gun;

import jab.module.BotInfo;
import jab.ModuleBot;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(ModuleBot bot) {
        super(bot);
    }

    @Override
    public void shoot() {
        BotInfo enemy = bot.enemy;
        if (enemy != null && enemy.distance < 100) { // Example condition
            bot.fireBullet(bot.getEnergy() / 2);
        }
    }

}