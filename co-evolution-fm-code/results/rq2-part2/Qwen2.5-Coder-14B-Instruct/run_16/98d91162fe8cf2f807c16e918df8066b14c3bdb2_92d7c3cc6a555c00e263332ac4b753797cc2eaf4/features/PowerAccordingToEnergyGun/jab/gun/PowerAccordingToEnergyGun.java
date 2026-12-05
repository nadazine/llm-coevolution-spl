package jab.gun;

import jab.module.Gun;
import jab.module.Module;
import jab.module.BulletInfoEnemy;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    @Override
    public void setPower(double energy) {
        bot.gun.setPower(energy);
    }

}