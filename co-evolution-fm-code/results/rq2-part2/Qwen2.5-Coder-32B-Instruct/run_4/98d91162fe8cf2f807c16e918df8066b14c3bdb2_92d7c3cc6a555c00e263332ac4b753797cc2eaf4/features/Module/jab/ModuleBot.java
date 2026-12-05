package jab;

import jab.gun.*;
import jab.movement.*;
import jab.targeting.*;
import jab.radar.*;
import jab.selectEnemy.*;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class ModuleBot extends AdvancedRobot {

    private Gun gun;
    private Movement movement;
    private Targeting targeting;
    private Radar radar;
    private SelectEnemy selectEnemy;

    public ModuleBot() {
        // Initialize specific parts based on the activated features
        gun = new ChaseBullet(); // Example: Change to the desired gun
        movement = new CircularRammingMovement(); // Example: Change to the desired movement
        targeting = new GuessFactorTargeting(); // Example: Change to the desired targeting
        radar = new SpotlightLock(); // Example: Change to the desired radar
        selectEnemy = new LastScannedSelectEnemy(this); // Example: Change to the desired select enemy
    }

    @Override
    public void run() {
        setBodyColor(jab.module.Special.antiqueWhite);
        setGunColor(jab.module.Special.antiqueWhite);
        setRadarColor(jab.module.Special.antiqueWhite);
        setBulletColor(jab.module.Special.antiqueWhite);
        setScanColor(jab.module.Special.antiqueWhite);

        while (true) {
            radar.scan();
            movement.move();
            gun.fire();
            execute();
        }
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        targeting.updateEnemyData(e, this);
        targeting.target(e, this, gun.chooseBulletPower(e, this));
        gun.onScannedRobot(e, this);
        movement.onScannedRobot(e, this);
        radar.onScannedRobot(e, this);
        selectEnemy.select();
    }

    public void onBulletHitBullet(BulletHitBulletEvent e) {
        gun.onBulletHitBullet(e, this);
    }

    public void onBulletHitBot(BulletHitBotEvent e) {
        gun.onBulletHitBot(e, this);
    }

    public void onHitByBullet() {
        movement.onHitByBullet(this);
    }
}