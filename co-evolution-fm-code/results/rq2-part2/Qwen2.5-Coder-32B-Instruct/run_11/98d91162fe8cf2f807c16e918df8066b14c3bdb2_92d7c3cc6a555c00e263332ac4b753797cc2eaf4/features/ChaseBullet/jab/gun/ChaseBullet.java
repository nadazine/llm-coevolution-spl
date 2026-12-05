package jab.gun;

import robocode.AdvancedRobot;
import robocode.BulletHitBulletEvent;
import robocode.BulletMissedEvent;
import robocode.ScannedRobotEvent;
import jab.module.Module;

import java.util.ArrayList;
import java.util.List;

public class ChaseBullet extends Module {

    private final List<Double> bulletDistances = new ArrayList<>();

    public ChaseBullet(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double firePower = Math.min(bot.getEnergy() / 3, 3);
        bot.setFire(firePower);
    }

    @Override
    public void onBulletMissed(BulletMissedEvent event) {
        bulletDistances.add(event.getBullet().getDistance());
        if (bulletDistances.size() > 5) bulletDistances.remove(0);
    }

    @Override
    public void onBulletHitBullet(BulletHitBulletEvent event) {
        bulletDistances.add(event.getBullet().getDistance());
        if (bulletDistances.size() > 5) bulletDistances.remove(0);
    }
}