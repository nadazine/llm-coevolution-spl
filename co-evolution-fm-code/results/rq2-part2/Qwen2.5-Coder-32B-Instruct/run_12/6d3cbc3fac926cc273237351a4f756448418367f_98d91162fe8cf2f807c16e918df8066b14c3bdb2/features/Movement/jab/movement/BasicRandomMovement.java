package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class BasicRandomMovement extends BaseMovement {
    public BasicRandomMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Basic random movement
        AdvancedRobot robot = bot.robot;
        robot.setAhead(100 * (Math.random() > 0.5 ? 1 : -1));
        robot.setTurnRight(360 * Math.random());
    }
}