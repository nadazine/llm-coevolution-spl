package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class DistancingMovement extends BaseMovement {
    public DistancingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Movement to keep distance from the enemy
        AdvancedRobot robot = bot.robot;
        if (bot.enemy != null) {
            double headingTowardsEnemy = robocode.util.Utils.normalRelativeAngleDegrees(Math.toDegrees(Math.atan2(bot.enemy.y - robot.getY(), bot.enemy.x - robot.getX())) - robot.getHeading());
            double distanceFromEnemy = robocode.util.Utils.distance(robot.getX(), robot.getY(), bot.enemy.x, bot.enemy.y);
            if (distanceFromEnemy < 300) {
                robot.setTurnRight(headingTowardsEnemy + 180);
                robot.setAhead(100);
            } else {
                robot.setAhead(100);
            }
        }
    }
}