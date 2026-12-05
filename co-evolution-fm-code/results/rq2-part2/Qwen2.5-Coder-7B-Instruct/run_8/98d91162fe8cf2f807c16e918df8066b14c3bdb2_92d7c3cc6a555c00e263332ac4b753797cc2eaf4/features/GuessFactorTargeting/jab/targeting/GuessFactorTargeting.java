package jab.targeting;

import jab.module.BulletInfo;
import jab.module.Module;
import jab.module.Targeting;

public class GuessFactorTargeting implements Targeting {
    private Module bot;

    public GuessFactorTargeting(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Logic to guess the factor of the target
        // This is a placeholder for actual implementation
        bot.targetAngle = bot.radar.getHeading() + (bot.heading - bot.enemyHeading) * bot.guessFactor;
    }
}