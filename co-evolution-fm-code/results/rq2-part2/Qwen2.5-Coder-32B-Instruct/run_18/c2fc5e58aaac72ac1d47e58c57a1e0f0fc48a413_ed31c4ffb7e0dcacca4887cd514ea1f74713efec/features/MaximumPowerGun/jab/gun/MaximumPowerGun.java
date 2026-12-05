package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class MaximumPowerGun extends Gun {

    public MaximumPowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        bot.fire(bot.enemy.distance);
    }

}