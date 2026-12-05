package jab;

import jab.radar.*;
import jab.targeting.*;
import jab.movement.*;
import jab.gun.*;
import jab.selectEnemy.*;
import jab.special.*;

public class ModuleBot extends Module {
    // Radar alternatives
    private Radar radar;
    // Targeting alternatives
    private Targeting targeting;
    // Movement alternatives
    private Movement movement;
    // Gun alternatives
    private Gun gun;
    // SelectEnemy alternatives
    private SelectEnemy selectEnemy;
    // Special alternatives
    private Special special;

    public ModuleBot() {
        // Example initialization, change to desired alternatives
        this.radar = new SpinningRadar(this);
        this.targeting = new HeadOnTargeting(this);
        this.movement = new KeyboardMovement(this);
        this.gun = new CeaseFireGun(this);
        this.selectEnemy = new ClosestSelectEnemy(this);
        this.special = new WallsAvoider(this);
    }

    // Getters for radar, targeting, etc.
    public Radar getRadar() {
        return radar;
    }

    public void setRadar(Radar radar) {
        this.radar = radar;
    }

    public Targeting getTargeting() {
        return targeting;
    }

    public void setTargeting(Targeting targeting) {
        this.targeting = targeting;
    }

    public Movement getMovement() {
        return movement;
    }

    public void setMovement(Movement movement) {
        this.movement = movement;
    }

    public Gun getGun() {
        return gun;
    }

    public void setGun(Gun gun) {
        this.gun = gun;
    }

    public SelectEnemy getSelectEnemy() {
        return selectEnemy;
    }

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        this.selectEnemy = selectEnemy;
    }

    public Special getSpecial() {
        return special;
    }

    public void setSpecial(Special special) {
        this.special = special;
    }

    // Execution methods (assuming those exist)
    public void execute() {
        radar.scan();
        targeting.fire();
        movement.move();
        special.execute();
    }
}