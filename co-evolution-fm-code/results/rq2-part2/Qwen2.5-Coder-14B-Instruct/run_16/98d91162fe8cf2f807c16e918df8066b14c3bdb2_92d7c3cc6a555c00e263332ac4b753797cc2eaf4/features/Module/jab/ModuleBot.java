package jab;

import jab.module.Module;
import jab.gun.CeaseFireGun;
import jab.gun.MouseClickGun;
import jab.gun.FireWhenEnemyCloseGun;
import jab.gun.DistancePowerGun;
import jab.gun.PowerAccordingToEnergyGun;
import jab.gun.PowerAccordingToEnemyEnergyGun;
import jab.gun.ChaseBullet;
import jab.gun.MinimumPowerGun;

public class ModuleBot extends Module {

    Gun selectedGun;

    public ModuleBot() {
        selectedGun = new CeaseFireGun(this);
    }

    public void setGun(Gun gun) {
        selectedGun = gun;
    }

    public void fire() {
        selectedGun.fire();
    }

    public void setPower(double power) {
        selectedGun.setPower(power);
    }

}