package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;
import jab.module.Gun;
import jab.module.BotInfo;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    public void fireScannedRobot(ScannedRobotEvent e) {
        BotInfo enemy = bot.botsInfo.get(e.getName());
        double power = Math.min(((AdvancedRobot) bot.robot).getEnergy(), 3);
        if (enemy != null) {
            power = Math.min(power, enemy.energy);
        }
        ((AdvancedRobot) bot.robot).fire(power);
    }

    public void onSelectTarget() {}
}