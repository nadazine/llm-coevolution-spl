package jab.gun;

import robocode.AdvancedRobot;
import robocode.BulletHitBotEvent;
import robocode.BulletHitBulletEvent;

public class ChaseBullet {

    public ChaseBullet() {}

    public void onBulletHitBullet(BulletHitBulletEvent e, AdvancedRobot robot) {
        // Implement logic to chase the bullet
        // For demonstration, we'll just turn towards the direction of the reflected bullet
        double angle = e.getBearing() + 180;
        robot.setTurnRadarLeft(angle);
    }

    public void onBulletHitBot(BulletHitBotEvent e, AdvancedRobot robot) {
        // Implement logic to chase the bullet
        // For demonstration, we'll just turn towards the direction of the impact
        double angle = e.getBearing();
        robot.setTurnRadarLeft(angle);
    }
}