package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class RandomAreaMovement implements Movement {

    private Module bot;

    public RandomAreaMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Random area movement logic here
    }
}