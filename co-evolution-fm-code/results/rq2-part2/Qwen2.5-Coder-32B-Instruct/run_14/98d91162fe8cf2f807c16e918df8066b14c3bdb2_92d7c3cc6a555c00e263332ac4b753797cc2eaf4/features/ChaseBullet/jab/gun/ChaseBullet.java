package jab.gun;

import jab.module.Gun;
import jab.module.BotInfo;
import robocode.BulletHitEvent;
import robocode.BulletMissedEvent;
import robocode.ScannedRobotEvent;

public class ChaseBullet extends Gun {

    public ChaseBullet(BotInfo botInfo) {
        super(botInfo);
    }

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        // Implementation to chase enemy bullets
    }

    @Override
    public void onBulletHit(BulletHitEvent event) {
        fireBullet(event.getEnergy());
    }

    @Override
    public void onBulletMissed(BulletMissedEvent event) {
        // Optional behavior on bullet missed
    }
}