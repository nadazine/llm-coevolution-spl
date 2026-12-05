package jab.targeting;
import jab.module.Module;
import jab.module.Targeting;
import robocode.ScannedRobotEvent;
public class RandomTargeting extends Targeting {
    public RandomTargeting(Module bot) {
        super(bot);
    }
    @Override
    public void target(ScannedRobotEvent e) {
        double randomAngle = Math.random() * 360;
        bot.getBot().setTurnGunRight(randomAngle);
    }
}