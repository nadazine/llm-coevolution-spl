package jab.gun;

import jab.ModuleBot;
import jab.module.Gun;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(ModuleBot bot) {
        super(bot);
    }

    @Override
    public boolean fire() {
        bot.setGunPower(0.1);
        bot.fireGun();
        return true;
    }

}