package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import jab.module.Targeting;

public class GuessFactorTargeting implements Targeting {
    private Module bot;

    public GuessFactorTargeting(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        BotInfo closestEnemy = null;
        double minimumDistance = Double.MAX_VALUE;

        for (BotInfo botInfo : bot.botsInfo.values()) {
            if (!botInfo.teammate && botInfo.distance < minimumDistance) {
                minimumDistance = botInfo.distance;
                closestEnemy = botInfo;
            }
        }

        if (closestEnemy != null) {
            bot.enemy = closestEnemy;
        }
    }
}