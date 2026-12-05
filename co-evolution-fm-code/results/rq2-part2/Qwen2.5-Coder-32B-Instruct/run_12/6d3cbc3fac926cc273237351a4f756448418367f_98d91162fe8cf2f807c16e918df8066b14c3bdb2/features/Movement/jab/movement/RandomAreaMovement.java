package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class RandomAreaMovement extends BaseMovement {
    public RandomAreaMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Movement to a random area
        AdvancedRobot robot = bot.robot;
        robot.setTurnRight((Math.random() - 0.5) * 360);
        robot.setAhead(100);
        robot.setTurnRight((Math.random() - 0.5) * 360);
        robot.setAhead(100);
    }
}