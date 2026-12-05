package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class PerpendicularMovement extends BaseMovement {
    public PerpendicularMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Perpendicular movement with more complexity
        AdvancedRobot robot = bot.robot;
        double angle = robocode.util.Utils.normalRelativeAngleDegrees(robot.battingAngle - robot.getHeading() + 90);
        robot.setTurnRight(angle);
        robot.setAhead(100);
    }
}