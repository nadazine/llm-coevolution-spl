package jab.targeting;
import jab.module.Module;
import robocode.HitRobotEvent;
import robocode.ScannedRobotEvent;

public class PatternMatching extends Targeting {
    public PatternMatching(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Implement pattern matching targeting logic here
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        // Implement response to hitting a robot
    }
}