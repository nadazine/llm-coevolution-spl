package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Implement guess factor targeting logic here
        // Example:
        // bot.gun.turnRight(bot.enemy.bearing);
        // bot.gun.fire(2);
    }
}