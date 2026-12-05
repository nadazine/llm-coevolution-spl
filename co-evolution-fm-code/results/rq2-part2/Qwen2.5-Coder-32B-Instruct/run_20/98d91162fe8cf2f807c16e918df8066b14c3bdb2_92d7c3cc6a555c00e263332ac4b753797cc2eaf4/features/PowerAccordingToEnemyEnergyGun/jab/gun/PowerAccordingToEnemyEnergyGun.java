package jab.gun;
import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;
public class PowerAccordingToEnemyEnergyGun extends Gun {
    public PowerAccordingToEnemyEnergyGun(AdvancedRobot bot) {
        super(bot);
    }
    @Override
    public void doGun() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double power = Math.min(bot.getEnergy(), enemy.energy / 4);
            bot.fire(power);
        }
    }
}