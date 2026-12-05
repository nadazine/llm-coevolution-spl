package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;

public class BasicRandomMovement extends Movement {

    public BasicRandomMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement basic random movement logic here
        robot.setRandomHeading();
        robot.ahead(100);
    }
}