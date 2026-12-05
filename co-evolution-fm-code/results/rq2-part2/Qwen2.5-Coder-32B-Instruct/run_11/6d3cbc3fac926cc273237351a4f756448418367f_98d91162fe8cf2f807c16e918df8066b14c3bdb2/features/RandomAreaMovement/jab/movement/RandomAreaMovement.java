package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;

public class RandomAreaMovement extends Movement {

    public RandomAreaMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement random area movement logic here
        robot.setRandomHeading();
        robot.ahead(100);
    }
}