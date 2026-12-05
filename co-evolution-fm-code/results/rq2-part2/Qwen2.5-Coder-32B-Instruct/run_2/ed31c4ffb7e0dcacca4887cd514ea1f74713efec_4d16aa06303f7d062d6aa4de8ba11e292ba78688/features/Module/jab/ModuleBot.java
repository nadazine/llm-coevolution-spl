package jab;

import jab.module.BulletInfo;
import jab.module.BulletInfoEnemy;
import jab.module.Gun;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Special;
import jab.module.Targeting;
import robocode.BulletHitBulletEvent;
import robocode.BulletHitEvent;
import robocode.HitByBulletEvent;
import robocode.HitRobotEvent;
import robocode.HittedByBulletBotEvent;
import robocode.ScannedRobotEvent;

public class ModuleBot extends Module {
    Radar selectedRadar;
    Targeting selectedTargeting;
    Movement selectedMovement;
    Gun selectedGun;
    SelectEnemy selectedSelectEnemy;
    Special selectedSpecial;

    public ModuleBot() {
        super();
        selectedRadar = new SpinningRadar();
        // You can change the default radar to any of the newly added features
        // For example: selectedRadar = new TheInfinityLockRadar();
    }

    @Override
    public void run() {
        super.run();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        selectedRadar.onScannedRobot(e);
        selectedTargeting.onScannedRobot(e);
    }

    @Override
    public void onHitRobot(HitRobotEvent event) {
        selectedMovement.onHitRobot(event);
        super.onHitRobot(event);
    }

    @Override
    public void onHitByBullet(HitByBulletEvent event) {
        selectedMovement.onHitByBullet(event);
        super.onHitByBullet(event);
    }

    @Override
    public void onHittedByBulletBotEvent(HittedByBulletBotEvent event) {
        selectedMovement.onHittedByBulletBotEvent(event);
        super.onHittedByBulletBotEvent(event);
    }

    @Override
    public void onBulletHitBullet(BulletHitBulletEvent event) {
        selectedGun.onBulletHitBullet(event);
        super.onBulletHitBullet(event);
    }

    @Override
    public void onBulletHit(BulletHitEvent event) {
        selectedGun.onBulletHit(event);
        super.onBulletHit(event);
    }

    // Other methods...
}