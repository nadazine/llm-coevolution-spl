package jab.gun;

import jab.module.Module;

public class PowerAccordingToEnemyEnergyGun extends Gun {
    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        double enemyEnergy = bot.radar.getClosestEnemy().energy;
        double power = (enemyEnergy + 1) / (enemyEnergy + 100);
        bot.gun.setPower(power);
        super.fire();
    }
}