package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    public void onScannedRobot() {
        BotInfo enemy = bot.enemy;
        // Implement the FireWhenEnemyCloseGun logic
    }

    @Override
    public void fire() {
        // Fire when enemy is close
    }
}