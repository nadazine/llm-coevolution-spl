package jab;

import jab.module.*;
import jab.radar.*;

public class ModuleBot extends Module {
    private Radar selectedRadar;
    private Targeting selectedTargeting;
    private Movement selectedMovement;
    private SelectEnemy selectedSelectEnemy;
    private Gun selectedGun;
    private Special selectedSpecial;

    public ModuleBot() {
        // Initialize with default implementations
        selectedRadar = new SpinningRadar();
        selectedTargeting = new HeadOnTargeting(this);
        selectedMovement = new KeyboardMovement(this);
        selectedSelectEnemy = new ClosestSelectEnemy(this);
        selectedGun = new CeaseFireGun(this);
        selectedSpecial = new Special(this);
    }

    public void setRadar(Radar radar) {
        selectedRadar = radar;
    }

    public void setTargeting(Targeting targeting) {
        selectedTargeting = targeting;
    }

    public void setMovement(Movement movement) {
        selectedMovement = movement;
    }

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        selectedSelectEnemy = selectEnemy;
    }

    public void setGun(Gun gun) {
        selectedGun = gun;
    }

    public void setSpecial(Special special) {
        selectedSpecial = special;
    }

    public Radar getRadar() {
        return selectedRadar;
    }

    public Targeting getTargeting() {
        return selectedTargeting;
    }

    public Movement getMovement() {
        return selectedMovement;
    }

    public SelectEnemy getSelectEnemy() {
        return selectedSelectEnemy;
    }

    public Gun getGun() {
        return selectedGun;
    }

    public Special getSpecial() {
        return selectedSpecial;
    }

    // Other methods and logic for the bot
}