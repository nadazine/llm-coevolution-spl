package jab;

import jab.movement.NoMovement;
import jab.movement.KeyboardMovement;
import jab.selectEnemy.WeakestSelectEnemy;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.ClosestSelectEnemy;
import jab.targeting.HeadOnTargeting;
import jab.targeting.LinearTargeting;
import jab.targeting.MouseTargeting;
import jab.radar.SpinningRadar;
import jab.radar.MouseRadar;
import jab.gun.MaximumPowerGun;
import jab.gun.NoFireGun;
import jab.gun.MouseClickGun;
import jab.module.Module;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    Movement selectedMovement;
    Targeting selectedTargeting;
    Radar selectedRadar;
    Gun selectedGun;

    public ModuleBot() {
        if (this.hasFeature('Radar', 'SpinningRadar')) {
            selectedRadar = new SpinningRadar(this);
        } else if (this.hasFeature('Radar', 'MouseRadar')) {
            selectedRadar = new MouseRadar(this);
        }

        if (this.hasFeature('Targeting', 'HeadOnTargeting')) {
            selectedTargeting = new HeadOnTargeting(this);
        } else if (this.hasFeature('Targeting', 'LinearTargeting')) {
            selectedTargeting = new LinearTargeting(this);
        } else if (this.hasFeature('Targeting', 'MouseTargeting')) {
            selectedTargeting = new MouseTargeting(this);
        }

        if (this.hasFeature('Movement', 'NoMovement')) {
            selectedMovement = new NoMovement(this);
        } else if (this.hasFeature('Movement', 'KeyboardMovement')) {
            selectedMovement = new KeyboardMovement(this);
        }

        if (this.hasFeature('SelectEnemy', 'WeakestSelectEnemy')) {
            selectedSelectEnemy = new WeakestSelectEnemy(this);
        } else if (this.hasFeature('SelectEnemy', 'StrongestSelectEnemy')) {
            selectedSelectEnemy = new StrongestSelectEnemy(this);
        } else if (this.hasFeature('SelectEnemy', 'ClosestSelectEnemy')) {
            selectedSelectEnemy = new ClosestSelectEnemy(this);
        }

        if (this.hasFeature('Gun', 'MaximumPowerGun')) {
            selectedGun = new MaximumPowerGun(this);
        } else if (this.hasFeature('Gun', 'CeaseFireGun')) {
            selectedGun = new NoFireGun(this);
        } else if (this.hasFeature('Gun', 'MouseClickGun')) {
            selectedGun = new MouseClickGun(this);
        }
    }

    public void doBotActions() {
        selectedMovement.move();
        selectedRadar.scan();
        selectedSelectEnemy.select();
        selectedTargeting.target();
        selectedGun.fire();
    }
}