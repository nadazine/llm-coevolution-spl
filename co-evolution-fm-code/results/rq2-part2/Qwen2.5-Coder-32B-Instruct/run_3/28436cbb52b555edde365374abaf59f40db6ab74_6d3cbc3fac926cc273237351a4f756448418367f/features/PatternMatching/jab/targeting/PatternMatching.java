package jab.targeting;
import jab.module.Module;
import jab.module.Targeting;
import robocode.ScannedRobotEvent;
public class PatternMatching extends Targeting {
    public PatternMatching(Module bot) {
        super(bot);
    }
    @Override
    public void target(ScannedRobotEvent e) {
        // Advanced pattern matching logic goes here
        // For simplicity, just aim at the scanned robot for now
        double absBearing = bot.getHeadingRadians() + e.getBearingRadians();
        bot.getBot().setTurnGunRightRadians(Math.toDegrees(absBearing - bot.getGunHeadingRadians()));
    }
}