package jab.targeting;
import jab.module.Module;
import robocode.HitRobotEvent;
import robocode.ScannedRobotEvent;

public class AngularTargeting extends Targeting {
    public AngularTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Implement angular targeting logic here
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        // Implement response to hitting a robot
    }
}