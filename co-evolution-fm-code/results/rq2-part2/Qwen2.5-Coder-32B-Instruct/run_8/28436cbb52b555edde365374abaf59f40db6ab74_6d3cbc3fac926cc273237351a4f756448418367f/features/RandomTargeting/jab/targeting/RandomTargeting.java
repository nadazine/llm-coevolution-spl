package jab.targeting;

import jab.module.Module;

import java.util.Random;
import robocode.ScannedRobotEvent;

public class RandomTargeting extends Module {

    private Random random = new Random();

    public RandomTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Implement Random Targeting logic here
        if (random.nextBoolean()) {
            // Example logic: random aim
        }
    }
}