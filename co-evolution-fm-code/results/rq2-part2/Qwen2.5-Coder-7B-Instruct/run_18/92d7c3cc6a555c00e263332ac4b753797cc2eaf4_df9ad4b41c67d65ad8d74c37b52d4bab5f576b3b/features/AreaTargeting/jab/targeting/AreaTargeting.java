package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;

public class AreaTargeting {
    private Module bot;

    public AreaTargeting(Module bot) {
        this.bot = bot;
    }

    public void target() {
        for (BotInfo e : bot.botsInfo.values()) {
            if (!e.teammate && e.distance < 100) {
                bot.setTurnGun((float) Math.toDegrees(Math.atan2(e.y - bot.myLocation.y, e.x - bot.myLocation.x)) - bot.getGunHeadingRadians());
                bot.setFire((float) Math.min(3, e.power));
            }
        }
    }
}