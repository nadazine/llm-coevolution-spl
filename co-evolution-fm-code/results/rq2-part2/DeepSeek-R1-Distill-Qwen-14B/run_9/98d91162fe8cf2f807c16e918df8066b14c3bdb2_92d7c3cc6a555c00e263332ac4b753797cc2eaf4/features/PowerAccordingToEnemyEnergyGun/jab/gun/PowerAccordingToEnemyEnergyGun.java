package jab.gun;

import jab.module.Gun;
import robocode.*;

public class PowerAccordingToEnemyEnergyGun extends Gun {
    @Override
    public void fire() {
        double enemyEnergy = enemyBot.getEnergy();
        double power = Math.min(1.0, Math.max(0.5, enemyEnergy / 100.0));
        bot.setGunPower(power);
        bot.fire();
    }
}