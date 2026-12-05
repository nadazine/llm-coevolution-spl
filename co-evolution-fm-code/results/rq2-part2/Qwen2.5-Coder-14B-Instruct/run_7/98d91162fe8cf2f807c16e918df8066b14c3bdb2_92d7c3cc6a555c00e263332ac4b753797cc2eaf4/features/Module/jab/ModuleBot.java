package jab;

import jab.gun.FireWhenEnemyCloseGun;
import jab.gun.DistancePowerGun;
import jab.module.Gun;

public class ModuleBot extends Module {

    public ModuleBot() {
        // Existing initializations
    }

    public void equipGun(String gunType) {
        switch (gunType) {
            case "FireWhenEnemyCloseGun":
                this.gun = new FireWhenEnemyCloseGun(this);
                break;
            case "DistancePowerGun":
                this.gun = new DistancePowerGun(this);
                break;
            default:
                // Existing gun types
                break;
        }
    }
}