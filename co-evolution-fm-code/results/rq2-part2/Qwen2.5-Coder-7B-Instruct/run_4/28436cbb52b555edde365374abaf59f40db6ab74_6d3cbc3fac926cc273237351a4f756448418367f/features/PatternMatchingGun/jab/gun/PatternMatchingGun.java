package jab.gun;

import jab.module.BulletInfo;
import jab.module.Gun;

import java.util.List;

public class PatternMatchingGun extends Gun {

    public PatternMatchingGun(Module bot) {
        super(bot);
    }

    public void fire() {
        for (BulletInfo bulletInfo : getBulletInfos()) {
            double direction = bulletInfo.heading - bot.heading;
            if (direction < 0) direction += 2 * Math.PI;
            if (direction <= Math.PI && direction > Math.PI / 2) {
                shootingDirection = direction + Math.PI / 2;
            } else if (direction > Math.PI && direction < 3 * Math.PI / 2) {
                shootingDirection = direction + Math.PI / 2;
            }
        }
    }
}