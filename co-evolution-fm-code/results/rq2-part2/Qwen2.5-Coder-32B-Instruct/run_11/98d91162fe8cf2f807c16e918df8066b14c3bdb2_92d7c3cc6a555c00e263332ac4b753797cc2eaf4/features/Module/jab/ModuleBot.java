package jab;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.*;
import jab.gun.*;
import jab.targeting.*;

public abstract class ModuleBot extends AdvancedRobot implements Module {

    protected Gun gun;
    protected Movement movement;
    protected Radar radar;
    protected SelectEnemy selectEnemy;
    protected Targeting targeting;
    protected Special special;

    public ModuleBot() {
        // Default initializations for modules
    }

    @Override
    public void run() {
        initialize();
        while (true) {
            execute();
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        movement.onScannedRobot(e);
        radar.onScannedRobot(e);
        gun.onScannedRobot(e);
        targeting.onScannedRobot(e);
        selectEnemy.onScannedRobot(e);
        special.onScannedRobot(e);
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        movement.onHitRobot(e);
        radar.onHitRobot(e);
        gun.onHitRobot(e);
        targeting.onHitRobot(e);
        selectEnemy.onHitRobot(e);
        special.onHitRobot(e);
    }

    @Override
    public void onHitByBullet(HitByBulletEvent e) {
        movement.onHitByBullet(e);
        radar.onHitByBullet(e);
        gun.onHitByBullet(e);
        targeting.onHitByBullet(e);
        selectEnemy.onHitByBullet(e);
        special.onHitByBullet(e);
    }

    @Override
    public void onBulletHitBullet(BulletHitBulletEvent e) {
        movement.onBulletHitBullet(e);
        radar.onBulletHitBullet(e);
        gun.onBulletHitBullet(e);
        targeting.onBulletHitBullet(e);
        selectEnemy.onBulletHitBullet(e);
        special.onBulletHitBullet(e);
    }

    @Override
    public void onBulletHit(BulletHitEvent e) {
        movement.onBulletHit(e);
        radar.onBulletHit(e);
        gun.onBulletHit(e);
        targeting.onBulletHit(e);
        selectEnemy.onBulletHit(e);
        special.onBulletHit(e);
    }

    @Override
    public void onBulletMissed(BulletMissedEvent e) {
        movement.onBulletMissed(e);
        radar.onBulletMissed(e);
        gun.onBulletMissed(e);
        targeting.onBulletMissed(e);
        selectEnemy.onBulletMissed(e);
        special.onBulletMissed(e);
    }

    @Override
    public void onPaint(Graphics2D g) {
        movement.onPaint(g);
        radar.onPaint(g);
        gun.onPaint(g);
        targeting.onPaint(g);
        selectEnemy.onPaint(g);
        special.onPaint(g);
    }

    private void initialize() {
        // Ensure all modules are initialized
    }

    private void execute() {
        scan();
        move();
        radar.scan();
        gun.fire();
    }
}