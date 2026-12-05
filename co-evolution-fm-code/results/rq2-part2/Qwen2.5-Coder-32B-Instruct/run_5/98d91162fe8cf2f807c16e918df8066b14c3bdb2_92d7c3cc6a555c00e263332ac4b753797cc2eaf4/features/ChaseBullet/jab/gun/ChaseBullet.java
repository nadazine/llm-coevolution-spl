package jab.gun;

import robocode.AdvancedRobot;
import robocode.BulletHitEvent;
import robocode.BulletMissedEvent;
import robocode.ScannedRobotEvent;

public class ChaseBullet extends Gun {

    public ChaseBullet(Module bot) {
        super(bot);
    }

    @Override
    public void run() {
        while (true) {
            execute();
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Chase bullet logic on scanned robot
    }

    @Override
    public void onBulletHit(BulletHitEvent e) {
        // Handle bullet hit event
    }

    @Override
    public void onBulletMissed(BulletMissedEvent e) {
        // Handle bullet missed event
    }
}