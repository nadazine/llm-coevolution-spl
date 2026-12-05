package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.BulletHitEvent;
import jab.module.Gun;

import java.util.ArrayList;
import java.util.List;

public class ChaseBullet extends Gun {
    private final List<BulletInfo> bulletsReceived = new ArrayList<>();
    
    public ChaseBullet(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.fire(3);
    }

    @Override
    public void onBulletHit(BulletHitEvent e) {
        double power = e.getBullet().getPower();
        double distance = e.getBullet().getDistanceTraveled();
        bulletsReceived.add(new BulletInfo(power, distance));
    }

    private class BulletInfo {
        double power;
        double distance;

        public BulletInfo(double power, double distance) {
            this.power = power;
            this.distance = distance;
        }
    }
}