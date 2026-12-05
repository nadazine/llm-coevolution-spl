package jab;

import jab.module.*;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    Movement selectedMovement;
    Radar selectedRadar;
    Gun selectedGun;
    Targeting selectedTargeting;

    public ModuleBot() {
        // Initialize default features
        selectedSelectEnemy = new ClosestSelectEnemy(this);
        selectedMovement = new NoMovement(this);
        selectedRadar = new FactorLock(this);
        selectedGun = new CeaseFireGun(this);
        selectedTargeting = new HeadOnTargeting(this); // Default to HeadOnTargeting
    }

    // Methods to set the selected features
    public void setSelectEnemy(SelectEnemy selectEnemy) {
        this.selectedSelectEnemy = selectEnemy;
    }

    public void setMovement(Movement movement) {
        this.selectedMovement = movement;
    }

    public void setRadar(Radar radar) {
        this.selectedRadar = radar;
    }

    public void setGun(Gun gun) {
        this.selectedGun = gun;
    }

    public void setTargeting(Targeting targeting) {
        this.selectedTargeting = targeting;
    }

    // Execute methods for each feature
    @Override
    public void run() {
        while (true) {
            selectedMovement.doMovement();
            selectedRadar.doRadar();
            selectedGun.doGun();
            selectedTargeting.doTargeting();
            execute();
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        selectedSelectEnemy.select();
        selectedTargeting.onScannedRobot(e);
        selectedGun.setTarget(getEnemy());
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        selectedTargeting.onHitRobot(e);
    }
}