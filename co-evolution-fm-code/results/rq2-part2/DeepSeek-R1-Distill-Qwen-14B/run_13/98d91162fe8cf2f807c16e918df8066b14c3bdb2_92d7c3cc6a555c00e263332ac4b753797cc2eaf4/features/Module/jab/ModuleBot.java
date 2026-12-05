package jab;

import module.*;

public class ModuleBot extends Module {
    public ModuleBot() {
        super();
    }

    // Additional code for new gun features
    public void setGunType(String type) {
        if (type.equals("FireWhenEnemyCloseGun")) {
            gun = new FireWhenEnemyCloseGun(this);
        } else if (type.equals("DistancePowerGun")) {
            gun = new DistancePowerGun(this);
        } else if (type.equals("PowerAccordingToEnergyGun")) {
            gun = new PowerAccordingToEnergyGun(this);
        } else if (type.equals("PowerAccordingToEnemyEnergyGun")) {
            gun = new PowerAccordingToEnemyEnergyGun(this);
        } else if (type.equals("ChaseBullet")) {
            gun = new ChaseBullet(this);
        } else if (type.equals("MinimumPowerGun")) {
            gun = new MinimumPowerGun(this);
        }
    }
}