package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.HitByBulletEvent;

public class EnemyDodgingMovement extends Movement {

    private AdvancedRobot robot;
    private double direction = 1;

    public EnemyDodgingMovement(Module bot) {
        super(bot);
        robot = bot.robot;
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        robot.setTurnGunRight(event.getBearing());
        robot.setFire(3);
    }

    @Override
    public void onHitByBullet(HitByBulletEvent event) {
        direction *= -1;
        robot.setBehind(100 * direction);
    }
}