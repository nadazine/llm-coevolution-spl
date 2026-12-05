package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class EnemyDodgingMovement extends BaseMovement {
    public EnemyDodgingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Dodging enemy bullets
        AdvancedRobot robot = bot.robot;
        for (BulletInfo e : bot.enemyBullets) {
            if (e.distanceToImpact < 50) {
                robot.setTurnRight(90 * (Math.random() > 0.5 ? 1 : -1));
                robot.setAhead(100);
                return;
            }
        }
        robot.setAhead(100);
        robot.setTurnRight(10);
    }
}