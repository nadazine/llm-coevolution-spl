package jab;

import robocode.AdvancedRobot;
import robocode.RobotStatus;
import jab.module.Gun;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Targeting;
import jab.gun.*;
import jab.movement.*;
import jab.radar.*;
import jab.selectEnemy.*;
import jab.targeting.*;

import jab.gun.FireWhenEnemyCloseGun;
import jab.gun.DistancePowerGun;
import jab.gun.PowerAccordingToEnergyGun;
import jab.gun.PowerAccordingToEnemyEnergyGun;
import jab.gun.ChaseBullet;
import jab.gun.MinimumPowerGun;
import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends AdvancedRobot {

    Gun selectedGun;
    Movement selectedMovement;
    Radar selectedRadar;
    SelectEnemy selectedSelectEnemy;
    Targeting selectedTargeting;

    public ModuleBot() {
        selectedGun = new FireWhenEnemyCloseGun(this);
        selectedMovement = new ButterflyMovement(this);
        selectedRadar = new MouseRadar(this);
        selectedSelectEnemy = new LastScannedSelectEnemy(this);
        selectedTargeting = new GuessFactorTargeting(this, selectedGun);
    }

    public void run() {
        while (true) {
            selectedGun.run();
            selectedMovement.run();
            selectedRadar.run();
            selectedSelectEnemy.run();
            selectedTargeting.run();
        }
    }

    @Override
    public final void onScannedRobot(RobotStatus enemy) {
        selectedGun.onScannedRobot();
        selectedMovement.onScannedRobot();
        selectedRadar.onScannedRobot();
        selectedSelectEnemy.onScannedRobot();
        selectedTargeting.onScannedRobot();
    }

    @Override
    public final void onRobotDeath(RobotStatus robot) {
        selectedGun.onRobotDeath();
        selectedMovement.onRobotDeath();
        selectedRadar.onRobotDeath();
        selectedSelectEnemy.onRobotDeath();
        selectedTargeting.onRobotDeath();
    }

    @Override
    public final void onHitRobot(RobotStatus robot) {
        selectedGun.onHitRobot();
        selectedMovement.onHitRobot();
        selectedRadar.onHitRobot();
        selectedSelectEnemy.onHitRobot();
        selectedTargeting.onHitRobot();
    }

    @Override
    public final void onHitWall() {
        selectedGun.onHitWall();
        selectedMovement.onHitWall();
        selectedRadar.onHitWall();
        selectedSelectEnemy.onHitWall();
        selectedTargeting.onHitWall();
    }

    @Override
    public final void onBulletHit(RobotStatus robot) {
        selectedGun.onBulletHit();
        selectedMovement.onBulletHit();
        selectedRadar.onBulletHit();
        selectedSelectEnemy.onBulletHit();
        selectedTargeting.onBulletHit();
    }

    @Override
    public final void onBulletHitBullet(RobotStatus bullet) {
        selectedGun.onBulletHitBullet();
        selectedMovement.onBulletHitBullet();
        selectedRadar.onBulletHitBullet();
        selectedSelectEnemy.onBulletHitBullet();
        selectedTargeting.onBulletHitBullet();
    }

    @Override
    public final void onBulletMissed() {
        selectedGun.onBulletMissed();
        selectedMovement.onBulletMissed();
        selectedRadar.onBulletMissed();
        selectedSelectEnemy.onBulletMissed();
        selectedTargeting.onBulletMissed();
    }

    @Override
    public final void onRoundEnded(RobotStatus myStatus, java.util.Enumeration<RobotStatus> enemyStatus) {
        selectedGun.onRoundEnded();
        selectedMovement.onRoundEnded();
        selectedRadar.onRoundEnded();
        selectedSelectEnemy.onRoundEnded();
        selectedTargeting.onRoundEnded();
    }
}