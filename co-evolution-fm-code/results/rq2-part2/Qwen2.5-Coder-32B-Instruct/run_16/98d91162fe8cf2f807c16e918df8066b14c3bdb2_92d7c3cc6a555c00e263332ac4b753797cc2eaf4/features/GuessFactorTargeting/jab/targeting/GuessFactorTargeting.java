package jab.targeting;

import jab.module.BotInfo;
import jab.module.Gun;
import jab.module.Radar;
import jab.module.Targeting;
import java.util.HashMap;
import java.util.Iterator;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(Targeting targeting) {
        super(targeting);
    }

    @Override
    public void aim() {
        if (bot.enemy != null) {
            HashMap<Integer, BulletInfo> bulletMap = bot.bulletInfo;
            Iterator<BulletInfo> iterator = bulletMap.values().iterator();
            double guessFactor = 0;
            while (iterator.hasNext()) {
                BulletInfo bullet = iterator.next();
                if (bullet.owner.getName().equals(bot.enemy.name)) {
                    guessFactor += 1;
                }
            }
            bot.setTurnGunRight(guessFactor * Math.toDegrees(bot.enemy.heading));
        }
    }
}