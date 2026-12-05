package jab.targeting;
import jab.module.Module;
import jab.module.Targeting;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class AngularTargeting extends Targeting {
    public AngularTargeting(Module bot) {
        super(bot);
    }
    @Override
    public void target(ScannedRobotEvent e) {
        double absAngle = bot.getHeadingRadians() + e.getBearingRadians();
        double turnAmount = Utils.normalRelativeAngle(absAngle - bot.getGunHeadingRadians());
        AdvancedRobot robot = (AdvancedRobot) bot.getBot();
        robot.turnGunRightRadians(turnAmount);
    }
}