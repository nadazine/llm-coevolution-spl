package jab.targeting;
import jab.module.Module;
import robocode.HitRobotEvent;
import robocode.ScannedRobotEvent;

public class CircularTargeting extends Targeting {
    public CircularTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Implement circular targeting logic here
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        // Implement response to hitting a robot
    }
}