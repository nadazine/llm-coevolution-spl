package jab.targeting;

import jab.module.Module;
import robocode.*;
import java.util.Random;

public class RandomTargeting extends Module {

    private Random random = new Random();

    public RandomTargeting(Module bot) {
        super(bot);
    }

    public void onUpdate(ScannedRobotEvent e) {
        // Implementation for random targeting
        double firingAngle = random.nextDouble() * 360;
        turnGunRight(firingAngle - getGunHeading());
        fire(1);
    }
}