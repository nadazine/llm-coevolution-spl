package jab.module;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.HitByBulletEvent;

public abstract class Gun extends Part {

    public Gun(Module bot) {
        super(bot);
    }

    public abstract void fireScannedRobot(ScannedRobotEvent e);

    public void onSelectTarget() {}

    public void onHitByBullet(HitByBulletEvent e) {}
}