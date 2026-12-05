package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {
    public PowerAccordingToEnergyGun(Module module) {
        super(module);
    }

    public void fire() {
        double energyRatio = module.energy / module.totalEnergy;
        module.setGunPower(module.gunPower * energyRatio);
        module.fire();
    }
}