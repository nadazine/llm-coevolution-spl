package jab.gun;

import robocode.Event;
import robocode.ScannedRobotEvent;
import robocode.util.Utils;
import jab.module.Module;
import jab.module.Gun;
import robocode.Robot;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        double returnFire = bot.enemy.energy * 0.1;
        double bulletPower = Math.max(0.1, Math.min(3.0, returnFire));
        double turnAngle = robocode.util.Utils.normalRelativeAngle(Utils.absoluteBearing(bot.getX(), bot.getY(), event.getX(), event.getY()) - bot.getGunHeadingRadians());
        bot.turnGunRight(turnAngle);
        bot.fire(bulletPower);
    }

    @Override
    public void onEvent(Event event) {}
}