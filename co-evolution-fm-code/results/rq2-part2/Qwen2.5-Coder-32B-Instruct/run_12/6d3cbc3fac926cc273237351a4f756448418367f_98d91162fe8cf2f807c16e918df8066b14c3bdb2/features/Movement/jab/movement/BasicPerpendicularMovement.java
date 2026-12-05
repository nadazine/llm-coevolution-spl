package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class BasicPerpendicularMovement extends BaseMovement {
    public BasicPerpendicularMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Basic perpendicular movement
        AdvancedRobot robot = bot.robot;
        robot.setTurnRight(90);
        robot.setAhead(100);
        robot.setTurnRight(-180);
        robot.setAhead(100);
    }
}