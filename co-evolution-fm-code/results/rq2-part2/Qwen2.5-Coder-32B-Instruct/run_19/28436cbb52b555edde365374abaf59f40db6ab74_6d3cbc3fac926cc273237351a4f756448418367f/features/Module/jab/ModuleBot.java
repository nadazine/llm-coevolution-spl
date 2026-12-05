package jab;

import jab.module.Targeting;
import jab.module.Gun;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Special;

public class ModuleBot extends Module {

    protected Targeting targeting;
    protected Gun gun;
    protected Movement movement;
    protected Radar radar;
    protected SelectEnemy selectEnemy;
    protected Special special;

    public ModuleBot() {
        // Example default initialization
        this.targeting = new LinearTargeting(this);
        this.gun = new MaximumPowerGun(this);
        this.movement = new NoMovement(this);
        this.radar = new MouseRadar(this);
        this.selectEnemy = new LeadersSelectEnemy(this);
        this.special = new Special(this);
    }

    public void setTargeting(Targeting targeting) {
        this.targeting = targeting;
    }

    public void setGun(Gun gun) {
        this.gun = gun;
    }

    public void setMovement(Movement movement) {
        this.movement = movement;
    }

    public void setRadar(Radar radar) {
        this.radar = radar;
    }

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        this.selectEnemy = selectEnemy;
    }

    public void setSpecial(Special special) {
        this.special = special;
    }

    @Override
    public void run() {
        while (true) {
            movement.move();
            radar.scan();
            selectEnemy.select();
            targeting.aim();
            gun.fire();
            execute();
        }
    }

    // Additional methods and initialization can be added as needed
}