package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class RelativeMirrorMovement extends BaseMovement {
    public RelativeMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Movement that mirrors the enemy's actions relative to the robot
        AdvancedRobot robot = bot.robot;
        if (bot.enemy != null) {
            double relativeAngle = robocode.util.Utils.normalRelativeAngleDegrees(robot.enemy.heading - robot.getHeading() + 180);
            robot.setTurnRight(relativeAngle);
            robot.setAhead(100);
        }
    }
}