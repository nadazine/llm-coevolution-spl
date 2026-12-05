package jab;

import jab.module.Module;
import jab.selectEnemy.LastScannedSelectEnemy;
import jab.gun.FireWhenEnemyCloseGun;
import jab.gun.DistancePowerGun;
import jab.gun.PowerAccordingToEnergyGun;
import jab.gun.PowerAccordingToEnemyEnergyGun;
import jab.gun.ChaseBullet;
import jab.gun.MinimumPowerGun;

public class ModuleBot extends Module {
    static SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);

    public ModuleBot() {
        // Constructor implementation
    }

    public void initializeGunFeatures() {
        if (FireWhenEnemyCloseGun.isEnabled()) {
            this.gun = new FireWhenEnemyCloseGun(this);
        } else if (DistancePowerGun.isEnabled()) {
            this.gun = new DistancePowerGun(this);
        } else if (PowerAccordingToEnergyGun.isEnabled()) {
            this.gun = new PowerAccordingToEnergyGun(this);
        } else if (PowerAccordingToEnemyEnergyGun.isEnabled()) {
            this.gun = new PowerAccordingToEnemyEnergyGun(this);
        } else if (ChaseBullet.isEnabled()) {
            this.gun = new ChaseBullet(this);
        } else if (MinimumPowerGun.isEnabled()) {
            this.gun = new MinimumPowerGun(this);
        }
    }
}