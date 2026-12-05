package jab.gun;
import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class ChaseBullet extends Gun {
    public ChaseBullet(AdvancedRobot bot) {
        super(bot);
    }
    @Override
    public void doGun() {
        // This is a placeholder for logic to chase bullets.
        // Placeholder logic to fire half power.
        bot.fire(1);
    }
    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        // Chase the bullet to the opponent.
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            bot.turnGunRightRadians(bot.getHeadingRadians() - bot.getGunHeadingRadians() + event.getBearingRadians());
            bot.fire(1);
        }
    }
}