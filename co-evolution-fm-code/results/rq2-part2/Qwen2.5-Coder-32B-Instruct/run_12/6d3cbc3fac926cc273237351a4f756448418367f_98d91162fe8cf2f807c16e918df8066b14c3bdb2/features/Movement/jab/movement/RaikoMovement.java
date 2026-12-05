package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class RaikoMovement extends BaseMovement {
    public RaikoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Raiko movement style
        AdvancedRobot robot = bot.robot;
        double time = robot.getTime();
        double xComponent = 100 * Math.sin(time / 10);
        double yComponent = 100 * Math.cos(time / 5);
        robot.setAhead(xComponent + yComponent);
        robot.setTurnRight(45);
    }
}