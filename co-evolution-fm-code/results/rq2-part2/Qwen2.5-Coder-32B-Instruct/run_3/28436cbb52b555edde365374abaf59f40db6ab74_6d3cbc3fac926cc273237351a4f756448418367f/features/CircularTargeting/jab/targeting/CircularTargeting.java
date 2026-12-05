package jab.targeting;
import jab.module.Module;
import jab.module.Targeting;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.awt.geom.Point2D;
public class CircularTargeting extends Targeting {
    public CircularTargeting(Module bot) {
        super(bot);
    }
    @Override
    public void target(ScannedRobotEvent e) {
        double absBearing = bot.getHeadingRadians() + e.getBearingRadians();
        double x = bot.getX() + e.getDistance() * Math.sin(absBearing);
        double y = bot.getY() + e.getDistance() * Math.cos(absBearing);
        double targetAngle = bot.getHeadingRadians() + Math.PI * 2 / 12; // Change heading
        ((AdvancedRobot) bot.getBot()).setTurnRadarRightRadians(targetAngle - bot.getRadarHeadingRadians());
        ((AdvancedRobot) bot.getBot()).setTurnGunRightRadians(Utils.normalRelativeAngle(absBearing - bot.getGunHeadingRadians()));
    }
}