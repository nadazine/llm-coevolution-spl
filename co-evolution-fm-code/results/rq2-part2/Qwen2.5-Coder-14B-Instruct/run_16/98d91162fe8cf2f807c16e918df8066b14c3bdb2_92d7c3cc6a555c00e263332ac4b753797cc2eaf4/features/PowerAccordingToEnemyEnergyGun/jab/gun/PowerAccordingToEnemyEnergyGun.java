package jab.gun;

import jab.module.Gun;
import jab.module.Module;
import jab.module.BulletInfoEnemy;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    @Override
    public void setPower(double enemyEnergy) {
        bot.gun.setPower(enemyEnergy);
    }

}