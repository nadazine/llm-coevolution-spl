package jab.gun;
import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;
public class DistancePowerGun extends Gun {
    public DistancePowerGun(AdvancedRobot bot) {
        super(bot);
    }
    @Override
    public void doGun() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double power = Math.max(1, 400 / enemy.distance);
            bot.fire(power);
        }
    }
}