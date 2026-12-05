package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class PerpendicularMirrorMovement extends BaseMovement {
    public PerpendicularMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Movement that mirrors the enemy's perpendicular actions
        AdvancedRobot robot = bot.robot;
        if (bot.enemy != null) {
            double mirrorAngle = robocode.util.Utils.normalRelativeAngleDegrees(robot.enemy.heading - robot.getHeading() + 180);
            if (Math.abs(mirrorAngle) <= 45) {
                robot.setAhead(100);
            } else {
                robot.setBack(100);
            }
            robot.setTurnRight(mirrorAngle);
        }
    }
}