package jab.gun;
import jab.module.Gun;
import robocode.AdvancedRobot;
public class MinimumPowerGun extends Gun {
    public MinimumPowerGun(AdvancedRobot bot) {
        super(bot);
    }
    @Override
    public void doGun() {
        bot.fire(0.1);
    }
}