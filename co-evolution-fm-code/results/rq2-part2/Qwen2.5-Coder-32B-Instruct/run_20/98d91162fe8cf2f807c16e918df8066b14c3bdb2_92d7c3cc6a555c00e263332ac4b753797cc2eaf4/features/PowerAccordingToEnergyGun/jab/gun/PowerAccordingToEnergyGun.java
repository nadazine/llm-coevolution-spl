package jab.gun;
import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;
public class PowerAccordingToEnergyGun extends Gun {
    public PowerAccordingToEnergyGun(AdvancedRobot bot) {
        super(bot);
    }
    @Override
    public void doGun() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double power = Math.min(bot.getEnergy(), enemy.energy);
            bot.fire(power);
        }
    }
}