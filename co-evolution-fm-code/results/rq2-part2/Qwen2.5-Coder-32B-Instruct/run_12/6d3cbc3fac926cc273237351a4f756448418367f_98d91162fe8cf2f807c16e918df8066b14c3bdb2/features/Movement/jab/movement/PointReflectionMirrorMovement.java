package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class PointReflectionMirrorMovement extends BaseMovement {
    public PointReflectionMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Movement that reflects the enemy's actions from a central point
        AdvancedRobot robot = bot.robot;
        if (bot.enemy != null) {
            double centerX = robocode.util.Utils.getBattleFieldWidth() / 2;
            double centerY = robocode.util.Utils.getBattleFieldHeight() / 2;
            double distX = robot.getX() - centerX;
            double distY = robot.getY() - centerY;
            double mirrorX = centerX - distX;
            double mirrorY = centerY - distY;
            double angle = robocode.util.Utils.normalRelativeAngleDegrees(Math.toDegrees(Math.atan2(mirrorY - robot.getY(), mirrorX - robot.getX())) - robot.getHeading());
            robot.setTurnRight(angle);
            robot.setAhead(100);
        }
    }
}