package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class CircularRammingMovement extends BaseMovement {
    public CircularRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Circular ramming towards enemies
        AdvancedRobot robot = bot.robot;
        if (bot.enemy != null) {
            double angle = robocode.util.Utils.normalRelativeAngleDegrees(
                Math.toDegrees(Math.atan2(bot.enemy.y - robot.getY(), bot.enemy.x - robot.getX())) - robot.getHeading() + 90
            );
            robot.setTurnRight(angle);
            robot.setAhead(100);
        }
    }
}