package jab.gun;
import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;
import robocode.HitRobotEvent;
public class FireWhenEnemyCloseGun extends Gun {
    public FireWhenEnemyCloseGun(AdvancedRobot bot) {
        super(bot);
    }
    @Override
    public void doGun() {
        BotInfo enemy = bot.enemy;
        if (enemy != null && enemy.distance < 300) {
            bot.fire(Math.min(3, bot.getEnergy()));
        }
    }
}