package jab;

import jab.module.SelectEnemy;
import jab.movement.NoMovement;
import jab.movement.QuietMovement;
import jab.movement.KeyboardMovement;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.WeakestSelectEnemy;
import jab.selectEnemy.ClosestSelectEnemy;
import jab.radar.SpinningRadar;
import jab.radar.MouseRadar;
import jab.targeting.HeadOnTargeting;
import jab.targeting.LinearTargeting;
import jab.targeting.MouseTargeting;
import jab.gun.MaximumPowerGun;
import jab.gun.NoFireGun;
import jab.gun.MouseClickGun;
import jab.module.Radar;
import jab.module.Targeting;
import jab.module.Movement;
import jab.module.Gun;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy;
    Movement selectedMovement;
    Radar selectedRadar;
    Targeting selectedTargeting;
    Gun selectedGun;

    public ModuleBot() {
        selectedSelectEnemy = new ClosestSelectEnemy(this);
        selectedMovement = new KeyboardMovement(this);
        selectedRadar = new SpinningRadar(this);
        selectedTargeting = new HeadOnTargeting(this);
        selectedGun = new MaximumPowerGun(this);
    }

    @Override
    public void run() {
        while (true) {
            selectedRadar.scan();
            selectedTargeting.target();
            selectedGun.fire();
            selectedMovement.move();
            execute();
        }
    }

    // Setters for features
    public void setSelectEnemy(SelectEnemy selectEnemy) {
        this.selectedSelectEnemy = selectEnemy;
    }

    public void setMovement(Movement movement) {
        this.selectedMovement = movement;
    }

    public void setRadar(Radar radar) {
        this.selectedRadar = radar;
    }

    public void setTargeting(Targeting targeting) {
        this.selectedTargeting = targeting;
    }

    public void setGun(Gun gun) {
        this.selectedGun = gun;
    }
}