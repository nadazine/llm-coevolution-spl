package jab.targeting;
import jab.module.Module;
import robocode.HitRobotEvent;
import robocode.ScannedRobotEvent;

import java.util.Random;

public class RandomTargeting extends Targeting {
    private Random random = new Random();

    public RandomTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Implement random targeting logic here
        turnTo(random.nextDouble() * 360);
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        // Implement response to hitting a robot
    }
}