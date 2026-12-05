package jab.gun;

import jab.ModuleBot;
import jab.module.Gun;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(ModuleBot bot) {
        super(bot);
    }

    @Override
    public boolean fire() {
        if (bot.getEnergy() > 50) {
            bot.setGunPower(3);
        } else if (bot.getEnergy() > 20) {
            bot.setGunPower(2);
        } else {
            bot.setGunPower(1);
        }
        bot.fireGun();
        return true;
    }

}