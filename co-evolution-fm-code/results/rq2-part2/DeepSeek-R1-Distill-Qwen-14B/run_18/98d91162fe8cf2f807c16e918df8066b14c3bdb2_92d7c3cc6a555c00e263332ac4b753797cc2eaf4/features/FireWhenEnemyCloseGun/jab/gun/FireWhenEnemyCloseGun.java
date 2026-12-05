package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {
    public FireWhenEnemyCloseGun(Module module) {
        super(module);
    }

    public void fire() {
        for (BotInfo bot : module.botsInfo.values()) {
            if (!bot.teammate && bot.distance < 200) {
                module.fireAt(bot);
                break;
            }
        }
    }
}