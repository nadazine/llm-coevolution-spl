package jab;

import jab.module.Module;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Targeting;
import jab.module.Gun;

public class ModuleBot extends Module {
    Movement movement;
    Radar radar;
    SelectEnemy selectEnemy;
    Targeting targeting;
    Gun gun;

    public ModuleBot() {
        movement = new NoMovement(this);
        radar = new NoRadar(this);
        selectEnemy = new NoSelectEnemy(this);
        targeting = new NoTargeting(this);
        gun = new CeaseFireGun(this);
    }

    @Override
    public void run() {
        movement.excut();
        radar.scanning();
        selectEnemy.select();
        targeting.target();
        gun.fire();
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

    public void setTargeting(Targeting targeting) {
        this.targeting = targeting;
    }

    public void setGun(Gun gun) {
        this.gun = gun;
    }
}