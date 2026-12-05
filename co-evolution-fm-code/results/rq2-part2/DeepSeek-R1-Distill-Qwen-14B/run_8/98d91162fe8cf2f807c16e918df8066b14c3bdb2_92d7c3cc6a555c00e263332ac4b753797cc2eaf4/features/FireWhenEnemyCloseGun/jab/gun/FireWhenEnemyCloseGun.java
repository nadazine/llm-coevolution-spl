package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;

public class FireWhenEnemyCloseGun extends Module {

    private BotInfo enemy;
    private double minRange;

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
        minRange = 2.0;
        enemy = bot.enemy;
    }

    public boolean fire() {
        if (enemy != null && enemy.distance <= minRange) {
            return true;
        }
        return false;
    }

    public void setMinRange(double range) {
        minRange = range;
    }
}