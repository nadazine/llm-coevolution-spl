package jab.targeting;
import jab.module.Module;
import robocode.HitRobotEvent;
import robocode.ScannedRobotEvent;

public class NoTargeting extends Targeting {
    public NoTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Do not implement any targeting logic
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        // Do not implement any response to hitting a robot
    }
}