package jab;

import jab.gun.CeaseFireGun;
import jab.movement.NoMovement;

public class ModuleBot extends Module {

    Gun gun;
    Movement movement;
    Radar radar;
    Targeting targeting;
    SelectEnemy selectEnemy;

    public ModuleBot() {
        // Initialize the components with the default implementations
        gun = new CeaseFireGun(this);
        movement = new NoMovement(this);
        radar = new SpinningRadar(this);
        targeting = new HeadOnTargeting(this);
        selectEnemy = new ClosestSelectEnemy(this);
    }

    // Additional methods to set different components
    public void setGun(Gun gun) {
        this.gun = gun;
    }

    public void setMovement(Movement movement) {
        this.movement = movement;
    }

    public void setRadar(Radar radar) {
        this.radar = radar;
    }

    public void setTargeting(Targeting targeting) {
        this.targeting = targeting;
    }

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        this.selectEnemy = selectEnemy;
    }

    // Implement the methods from the Module abstract class
    public void run() {
        while (true) {
            movement.move();
            radar.scan();
            selectEnemy.select();
            targeting.calculate();
            gun.fire();
            execute();
        }
    }

    // Additional helper methods
}