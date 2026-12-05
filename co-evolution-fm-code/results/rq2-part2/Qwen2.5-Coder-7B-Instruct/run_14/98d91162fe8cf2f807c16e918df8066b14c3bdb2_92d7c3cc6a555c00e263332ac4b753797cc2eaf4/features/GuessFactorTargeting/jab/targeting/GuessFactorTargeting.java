package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class GuessFactorTargeting implements SelectEnemy {
    private Module bot;

    public GuessFactorTargeting(Module bot) {
        this.bot = bot;
    }

    public void select() {
        // Implement logic to guess a target based on some factor
        BotInfo botInfo = new BotInfo();
        bot.enemy = botInfo;
    }
}