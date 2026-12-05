package jab.gun;

import jab.module.Gun;
import jab.module.Module;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(Module bot) {
        super(bot);
    }

    @Override
    public void setPower(double power) {
        bot.gun.setPower(Math.max(power, 0.1));
    }

}