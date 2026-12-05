package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;

public class PowerAccordingToEnemyEnergyGun extends Gun {
    public PowerAccordingToEnemyEnergyGun(Module module) {
        super(module);
    }

    public void fire() {
        double avgEnemyEnergy = 0;
        int enemyCount = 0;
        for (BotInfo bot : module.botsInfo.values()) {
            if (!bot.teammate && bot.energy > 0) {
                avgEnemyEnergy += bot.energy;
                enemyCount++;
            }
        }
        if (enemyCount > 0) {
            double enemyEnergyRatio = avgEnemyEnergy / (enemyCount * module.enemyEnergy);
            module.setGunPower(module.gunPower * enemyEnergyRatio);
        }
        module.fire();
    }
}