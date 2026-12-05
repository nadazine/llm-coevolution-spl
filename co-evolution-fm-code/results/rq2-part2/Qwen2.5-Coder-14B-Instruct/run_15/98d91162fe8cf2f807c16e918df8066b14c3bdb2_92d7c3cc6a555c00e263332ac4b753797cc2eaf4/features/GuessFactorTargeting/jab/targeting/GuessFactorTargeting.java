package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class GuessFactorTargeting extends SelectEnemy {

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void select() {
        // Implementation for GuessFactorTargeting
        // This is a placeholder for the actual logic
        bot.enemy = null;
    }

}