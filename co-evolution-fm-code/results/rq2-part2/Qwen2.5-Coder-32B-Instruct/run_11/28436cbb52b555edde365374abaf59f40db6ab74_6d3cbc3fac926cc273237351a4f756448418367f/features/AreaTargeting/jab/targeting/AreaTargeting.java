package jab.targeting;
import jab.module.Module;
import robocode.HitRobotEvent;
import robocode.ScannedRobotEvent;

public class AreaTargeting extends Targeting {
    public AreaTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Implement area targeting logic here
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        // Implement response to hitting a robot
    }
}