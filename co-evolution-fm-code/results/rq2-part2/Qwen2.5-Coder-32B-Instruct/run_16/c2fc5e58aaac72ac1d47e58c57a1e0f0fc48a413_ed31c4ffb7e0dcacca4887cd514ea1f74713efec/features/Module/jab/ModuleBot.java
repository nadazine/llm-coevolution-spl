// Updated to include NoMovement and CeaseFireGun options
package jab;

import jab.module.*;
import jab.gun.CeaseFireGun;
import jab.movement.NoMovement;
import jab.radar.*;
import jab.targeting.*;
import jab.selectEnemy.*;

public class ModuleBot extends Module {
    public ModuleBot() {
        super();
        // Initialize parts based on selected features
    }

    @Override
    public void init() {
        if (features.contains("NoMovement")) {
            this.movement = new NoMovement(this);
        } else if (features.contains("KeyboardMovement")) {
            this.movement = new KeyboardMovement(this);
        }

        if (features.contains("CeaseFireGun")) {
            this.gun = new CeaseFireGun(this);
        } else if (features.contains("MaximumPowerGun")) {
            this.gun = new MaximumPowerGun(this);
        } else if (features.contains("MouseClickGun")) {
            this.gun = new MouseClickGun(this);
        }

        if (features.contains("SpinningRadar")) {
            this.radar = new SpinningRadar(this);
        } else if (features.contains("MouseRadar")) {
            this.radar = new MouseRadar(this);
        }

        if (features.contains("HeadOnTargeting")) {
            this.targeting = new HeadOnTargeting(this);
        } else if (features.contains("LinearTargeting")) {
            this.targeting = new LinearTargeting(this);
        } else if (features.contains("MouseTargeting")) {
            this.targeting = new MouseTargeting(this);
        }

        if (features.contains("StrongestSelectEnemy")) {
            this.selectEnemy = new StrongestSelectEnemy(this);
        } else if (features.contains("WeakestSelectEnemy")) {
            this.selectEnemy = new WeakestSelectEnemy(this);
        } else if (features.contains("ClosestSelectEnemy")) {
            this.selectEnemy = new ClosestSelectEnemy(this);
        }
    }
}