package jab.targeting;
import jab.module.Module;
import jab.module.Targeting;
import robocode.ScannedRobotEvent;
import robocode.HitByBulletEvent;
public class BulletShielding extends Targeting {
    public BulletShielding(Module bot) {
        super(bot);
    }
    @Override
    public void target(ScannedRobotEvent e) {
        double absBearing = bot.getHeadingRadians() + e.getBearingRadians();
        bot.getBot().setTurnGunRightRadians(Math.toDegrees(absBearing - bot.getGunHeadingRadians()));
    }
    public void onHitByBullet(HitByBulletEvent event) {
        // Shielding logic goes here
    }
}