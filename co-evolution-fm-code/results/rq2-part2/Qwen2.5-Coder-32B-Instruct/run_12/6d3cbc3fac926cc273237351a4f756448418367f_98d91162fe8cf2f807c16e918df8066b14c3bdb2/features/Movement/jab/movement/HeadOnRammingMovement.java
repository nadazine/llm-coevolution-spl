package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class HeadOnRammingMovement extends BaseMovement {
    public HeadOnRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Ramming towards enemies
        AdvancedRobot robot = bot.robot;
        if (bot.enemy != null) {
            double angle = robocode.util.Utils.normalRelativeAngleDegrees(
                Math.toDegrees(Math.atan2(bot.enemy.y - robot.getY(), bot.enemy.x - robot.getX())) - robot.getHeading()
            );
            robot.setTurnRight(angle);
            robot.setAhead(100);
        }
    }
}