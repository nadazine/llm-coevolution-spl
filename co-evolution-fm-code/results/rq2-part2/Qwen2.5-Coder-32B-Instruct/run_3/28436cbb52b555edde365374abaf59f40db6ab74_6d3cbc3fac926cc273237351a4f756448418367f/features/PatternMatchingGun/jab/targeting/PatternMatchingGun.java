package jab.targeting;
import jab.module.Module;
import jab.module.Targeting;
import robocode.ScannedRobotEvent;
public class PatternMatchingGun extends Targeting {
    public PatternMatchingGun(Module bot) {
        super(bot);
    }
    @Override
    public void target(ScannedRobotEvent e) {
        // Pattern matching gun logic goes here
        // For simplicity, just aim at the scanned robot for now
        double absBearing = bot.getHeadingRadians() + e.getBearingRadians();
        bot.getBot().setTurnGunRightRadians(Math.toDegrees(absBearing - bot.getGunHeadingRadians()));
    }
}