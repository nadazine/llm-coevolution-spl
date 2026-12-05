package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class ChaseBullet extends Gun {

    public ChaseBullet(Module bot) {
        super(bot);
    }

    public void onScannedRobot() {
        BotInfo enemy = bot.enemy;
        // Implement the ChaseBullet logic
    }

    @Override
    public void fire() {
        // Implement the chase bullet logic
    }
}