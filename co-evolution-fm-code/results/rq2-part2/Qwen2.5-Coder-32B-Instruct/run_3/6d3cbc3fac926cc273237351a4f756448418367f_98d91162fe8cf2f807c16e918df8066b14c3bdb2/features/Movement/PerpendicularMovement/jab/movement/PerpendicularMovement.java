package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.BulletHitBotEvent;
import robocode.BulletHitBulletEvent;
import robocode.HitWallEvent;

public class PerpendicularMovement extends Movement {

    private double moveAngle = 90;
    private double lastTurnAngle = 0;
    private int moveDirection = 1;

    public PerpendicularMovement(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        lastTurnAngle = moveDirection * (moveAngle + e.getBearing());
        bot.robot.setTurnRight(lastTurnAngle);
        bot.robot.setAhead(e.getDistance() + 30);
    }

    @Override
    public void onHitWall(HitWallEvent event) {
        moveDirection *= -1;
        bot.robot.setTurnRight(lastTurnAngle);
    }

    @Override
    public void onBulletHitBullet(BulletHitBulletEvent event) {
        moveDirection *= -1;
        bot.robot.setTurnRight(lastTurnAngle);
    }

    @Override
    public void onBulletHitBot(BulletHitBotEvent event) {
        moveDirection *= -1;
        bot.robot.setTurnRight(lastTurnAngle);
    }
}