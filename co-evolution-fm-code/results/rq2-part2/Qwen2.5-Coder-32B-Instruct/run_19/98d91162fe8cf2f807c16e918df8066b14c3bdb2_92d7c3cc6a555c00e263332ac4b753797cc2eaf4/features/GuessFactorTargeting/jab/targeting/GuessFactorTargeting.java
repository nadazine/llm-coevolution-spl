package jab.targeting;

import robocode.Event;
import robocode.ScannedRobotEvent;
import robocode.util.Utils;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        BotInfo enemy = bot.enemy;
        double bulletPower = 2.0;
        double[] hits = new double[20];
        double angle = bot.getHeadingRadians() + event.getBearingRadians();
        double x = bot.getX() + Math.sin(angle) * event.getDistance();
        double y = bot.getY() + Math.cos(angle) * event.getDistance();
        enemy.x = x;
        enemy.y = y;

        int direction = 1;
        if (event.getVelocity() < 0) direction = -1;

        for (int i = 0; i < hits.length; i++) {
            double guessFactor = ((double) i - (hits.length / 2.0)) / ((hits.length / 2.0));
            double absoluteBearing = Utils.normalAbsoluteAngle(Math.atan2(enemy.y - bot.getY(), enemy.x - bot.getX()));
            double lateralVelocity = enemy.velocity * Math.sin(event.getHeadingRadians() - absoluteBearing) * direction;
            double guess = enemy.heading + Math.max(-1, Math.min(1, lateralVelocity / 11.0 * 11.0));
            double distance = Math.sqrt(Math.pow(x - bot.getX(), 2) + Math.pow(y - bot.getY(), 2));
            double travelTime = distance / (20 - 3 * bulletPower);
            double futureX = x + Math.sin(guess) * travelTime;
            double futureY = y + Math.cos(guess) * travelTime;
            hits[i] = getHitPercentage(futureX, futureY, guess);
        }

        double bestHit = 0;
        double bestGuessFactor = 0;

        for (int i = 0; i < hits.length; i++) {
            if (hits[i] > bestHit) {
                bestHit = hits[i];
                bestGuessFactor = ((double) i - (hits.length / 2.0)) / ((hits.length / 2.0));
            }
        }

        if (bestHit > 0.0) {
            double aimAngle = Utils.normalAbsoluteAngle(Math.atan2(enemy.y - bot.getY(), enemy.x - bot.getX())) + bestGuessFactor * Math.asin(8 / 11.0);
            double turnAngle = robocode.util.Utils.normalRelativeAngle(aimAngle - bot.getGunHeadingRadians());
            bot.turnGunRight(turnAngle);
            bot.fire(bulletPower);
        }
    }

    private double getHitPercentage(double x, double y, double heading) {
        // Simplified hit percentage calculation
        return 1.0;
    }

    @Override
    public void onEvent(Event event) {}
}