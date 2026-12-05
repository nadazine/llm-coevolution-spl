package jab;

import jab.module.SelectEnemy;
import jab.module.Radar;
import jab.module.Targeting;
import jab.module.Movement;
import jab.radar.TheInfinityLockRadar;
import jab.radar.WidthLock;
import jab.radar.TurnMultiplierLock;
import jab.radar.LazyLock;
import jab.radar.SpotlightLock;
import jab.radar.FancyRadar;
import jab.radar.FactorLock;
import jab.radar.SpinningRadar;
import jab.radar.MouseRadar;
import jab.targeting.MouseTargeting;
import jab.targeting.LinearTargeting;
import jab.targeting.HeadOnTargeting;
import jab.movement.KeyboardMovement;
import jab.movement.NoMovement;
import robocode.Event;
import robocode.HitBotEvent;
import robocode.BulletHitEvent;
import robocode.BulletHitBulletEvent;
import robocode.BulletMissedEvent;
import robocode.DeathEvent;
import robocode.HitByBulletEvent;
import robocode.HitRobotEvent;
import robocode.HitWallEvent;
import robocode.ScannedRobotEvent;
import robocode.RoundEndedEvent;
import robocode.RoundStartedEvent;
import robocode.WinEvent;
import robocode.YourRobotInCollisionWithBulletEvent;
import robocode.robotinterfaces.StandardRobot;

public class ModuleBot extends Module {

    private Radar selectedRadar = new SpinningRadar(this);

    public ModuleBot() {
        super();
    }

    public void setSelectedRadar(Radar radar) {
        this.selectedRadar = radar;
    }

    public Radar getSelectedRadar() {
        return this.selectedRadar;
    }

    @Override
    public void run() {
        while (true) {
            selectedRadar.radar();
            getMaxGun().fire(bulletPower);
            execute();
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        selectedRadar.onScannedRobot(e);
        selectedSelectEnemy.onScannedRobot(e);
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        // Handle event
    }

    @Override
    public void onHitByBullet(HitByBulletEvent e) {
        // Handle event
    }

    @Override
    public void onHitWall(HitWallEvent e) {
        // Handle event
    }

    @Override
    public void onBulletHit(BulletHitEvent e) {
        // Handle event
    }

    @Override
    public void onBulletMissed(BulletMissedEvent e) {
        // Handle event
    }

    @Override
    public void onBulletHitBullet(BulletHitBulletEvent e) {
        // Handle event
    }

    @Override
    public void onRoundStarted(RoundStartedEvent e) {
        // Handle event
    }

    @Override
    public void onRoundEnded(RoundEndedEvent e) {
        // Handle event
    }

    @Override
    public void onWin(WinEvent e) {
        // Handle event
    }

    @Override
    public void onDeath(DeathEvent e) {
        // Handle event
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
    }
}