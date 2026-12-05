package jab.gun;

import robocode.Event;
import robocode.ScannedRobotEvent;
import robocode.util.Utils;
import jab.module.Module;
import jab.module.Gun;
import robocode.Robot;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        double distance = event.getDistance();
        if (distance < 200) {
            double turnAngle = robocode.util.Utils.normalRelativeAngle(Utils.absoluteBearing(bot.getX(), bot.getY(), event.getX(), event.getY()) - bot.getGunHeadingRadians());
            bot.turnGunRight(turnAngle);
            bot.fire(Math.min(3.0, 1.1 * bot.energy));
        }
    }

    @Override
    public void onEvent(Event event) {}
}