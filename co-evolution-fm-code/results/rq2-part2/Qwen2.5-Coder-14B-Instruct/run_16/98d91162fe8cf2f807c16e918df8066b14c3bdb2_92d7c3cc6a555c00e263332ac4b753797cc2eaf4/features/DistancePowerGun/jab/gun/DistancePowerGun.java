package jab.gun;

import jab.module.Gun;
import jab.module.Module;
import jab.module.BulletInfoEnemy;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(Module bot) {
        super(bot);
    }

    @Override
    public void setPower(double distance) {
        bot.gun.setPower(100 - distance);
    }

}