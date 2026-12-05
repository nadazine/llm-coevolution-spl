package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;

public class CircularTargeting {
    private Module bot;

    public CircularTargeting(Module bot) {
        this.bot = bot;
    }

    public void target() {
        double angle = Math.atan2(bot.enemy.y - bot.myLocation.y, bot.enemy.x - bot.myLocation.x);
        bot.setTurnGun((float) Math.toDegrees(angle - bot.getGunHeadingRadians()) + 2 * Math.random() - 1);
        bot.setTurnRadar((float) Math.toDegrees(angle - bot.getRadarHeadingRadians()) + 2 * Math.random() - 1);
    }
}