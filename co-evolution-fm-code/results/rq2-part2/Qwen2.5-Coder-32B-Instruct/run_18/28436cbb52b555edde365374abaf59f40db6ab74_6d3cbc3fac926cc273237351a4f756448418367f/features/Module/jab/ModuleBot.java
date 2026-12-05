package jab;

import jab.module.Module;
import jab.module.SelectEnemy;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.Targeting;
import jab.module.Gun;
import jab.module.Special;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy;
    Movement selectedMovement;
    Radar selectedRadar;
    Targeting selectedTargeting;
    Gun selectedGun;
    Special selectedSpecial;

    public ModuleBot() {
        selectedSelectEnemy = new ClosestSelectEnemy(this);
        selectedMovement = new NoMovement(this);
        selectedRadar = new MouseRadar(this);
        selectedTargeting = new HeadOnTargeting(this); // Default targeting strategy
        selectedGun = new MaximumPowerGun(this);
        selectedSpecial = new AbsorbBulletShots(this);
    }

    public ModuleBot(SelectEnemy selectedSelectEnemy, Movement selectedMovement,
                   Radar selectedRadar, Targeting selectedTargeting,
                   Gun selectedGun, Special selectedSpecial) {
        this.selectedSelectEnemy = selectedSelectEnemy;
        this.selectedMovement = selectedMovement;
        this.selectedRadar = selectedRadar;
        this.selectedTargeting = selectedTargeting;
        this.selectedGun = selectedGun;
        this.selectedSpecial = selectedSpecial;
    }

    public void run() {
        while (true) {
            selectedRadar.scan();
            selectedSelectEnemy.select();
            selectedTargeting.performTargeting();
            selectedGun.fireBullet();
            selectedMovement.move();
            selectedSpecial.performSpecialAction();
            execute();
        }
    }

    public void onHitByBullet(javabots.BulletHitEvent e) {
        selectedSpecial.onHitByBullet(e);
    }

    public void onHitRobot(javabots.RobotHitEvent e) {
        selectedSpecial.onHitRobot(e);
    }

}