package jab.targeting;
import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;
public class GuessFactorTargeting extends Gun {
    public GuessFactorTargeting(AdvancedRobot bot) {
        super(bot);
    }
    @Override
    public void doGun() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double power = 3.0;
            double angle = enemy.headingRadians + Math.asin(8.0 / (20.0 - 3.0 * power + Math.abs(enemy.velocity)));
            bot.turnGunRightRadians(bot.normalRelativeAngleRadians(angle - bot.getGunHeadingRadians()));
            bot.fire(power);
        }
    }
}