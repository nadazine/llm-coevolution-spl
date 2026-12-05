package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;

public class TimeBasedRandomMovement extends Movement {

    public TimeBasedRandomMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement time-based random movement logic here
        robot.setRandomHeading();
        robot.ahead(100);
    }
}