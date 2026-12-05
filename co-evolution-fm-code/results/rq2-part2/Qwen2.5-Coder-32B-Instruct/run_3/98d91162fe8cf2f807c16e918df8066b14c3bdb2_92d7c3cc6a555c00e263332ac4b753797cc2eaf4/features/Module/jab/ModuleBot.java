package jab;

import jab.gun.Gun;
import jab.movement.Movement;
import jab.radar.Radar;
import jab.targeting.Targeting;
import jab.selectEnemy.SelectEnemy;
import jab.module.Module;

public class ModuleBot extends Module {
    Gun selectedGun;
    Movement selectedMovement;
    Radar selectedRadar;
    Targeting selectedTargeting;
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // By default, set NoMovement, NoTargeting, and NoRadar
        selectedMovement = new jab.movement.NoMovement(this);
        selectedTargeting = new jab.targeting.NoTargeting(this);
        selectedRadar = new jab.radar.NoRadar(this);
        selectedSelectEnemy = new jab.selectEnemy.NoSelectEnemy(this);
        selectedGun = new jab.gun.NoGun(this);
    }

    public void onSelectTarget() {
        selectedSelectEnemy.select();
    }

    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        selectedRadar.scan(e);
        selectedTargeting.onScannedRobot(e);
    }

    public void onHitRobot(robocode.HitRobotEvent e) {
        selectedTargeting.onHitRobot(e);
    }

    public void onHitByBullet(robocode.HitByBulletEvent e) {
        selectedGun.onHitByBullet(e);
    }

    public void fireScannedRobot(robocode.ScannedRobotEvent e) {
        selectedGun.fireScannedRobot(e);
    }

    public void move() {
        selectedMovement.move();
    }

    public void setGun(Gun gun) {
        selectedGun = gun;
    }

    public void setMovement(Movement movement) {
        selectedMovement = movement;
    }

    public void setRadar(Radar radar) {
        selectedRadar = radar;
    }

    public void setTargeting(Targeting targeting) {
        selectedTargeting = targeting;
    }

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        selectedSelectEnemy = selectEnemy;
    }
}