package jab;

import jab.gun.GPIO;
import jab.gun.Gun;
import jab.movement.Movement;
import jab.radar.Radar;
import jab.selectEnemy.SelectEnemy;
import jab.targeting.Targeting;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.util.Utils;

public class ModuleBot extends AdvancedRobot {

    private Movement movement;
    private Radar radar;
    private Gun gun;
    private Targeting targeting;
    private SelectEnemy selectEnemy;

    public void run() {
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);
        while (true) {
            execute();
        }
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        radar.scan(e);
        selectEnemy.select(e);
        targeting.target(e);
        gun.fire(e);
        movement.move();
    }

    public void onRobotDeath(jab.module.BotInfo e) {
        gun.onRobotDeath(e);
    }

    public void onHitWall() {
        if(movement != null) {
            movement.onHitWall();
        }
    }

    public void onHitByBullet(jab.module.BulletInfo e) {
        gun.onHitByBullet(e);
    }
}