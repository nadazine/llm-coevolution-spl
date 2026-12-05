package jab.targeting;
import jab.module.Module;
import jab.module.Targeting;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class PredictiveTargeting extends Targeting {
    public PredictiveTargeting(Module bot) {
        super(bot);
    }
    @Override
    public void target(ScannedRobotEvent e) {
        double absBearing = bot.getHeadingRadians() + e.getBearingRadians();
        double angle = Utils.normalAbsoluteAngle(absBearing - bot.getRadarHeadingRadians());
        ((AdvancedRobot) bot.getBot()).setTurnRadarRightRadians(Math.toDegrees(angle));
        double lateralVelocity = e.getVelocity() * Math.sin(e.getHeadingRadians() - absBearing);
        double distance = e.getDistance() + (lateralVelocity * 2);
        double heading = absBearing;
        double power = 3.0;
        double bulletSpeed = 20 - (power * 3);
        double deltaTime = 0;
        for (int i = 0; i < 50; i++) {
            deltaTime = distance / bulletSpeed;
            distance = distance - ((e.getVelocity() * deltaTime) * Math.sin(e.getHeadingRadians() - heading));
            heading = absBearing + (e.getHeadingRadians() - heading) * deltaTime;
        }
        angle = Utils.normalAbsoluteAngle(absBearing - bot.getGunHeadingRadians());
        ((AdvancedRobot) bot.getBot()).setTurnGunRightRadians(Math.toDegrees(angle));
    }
}