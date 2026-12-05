package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class StopAndGoMovement extends BaseMovement {
    public StopAndGoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Stop and go movement
        AdvancedRobot robot = bot.robot;
        if (Math.random() > 0.5) {
            robot.setAhead(100);
        } else {
            robot.setBack(100);
        }
        robot.setTurnRight(30 * (Math.random() > 0.5 ? 1 : -1));
    }
}