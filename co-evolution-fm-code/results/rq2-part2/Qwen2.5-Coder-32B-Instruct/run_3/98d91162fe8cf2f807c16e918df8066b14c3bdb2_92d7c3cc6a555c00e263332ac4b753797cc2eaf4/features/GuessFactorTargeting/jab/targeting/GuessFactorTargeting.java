package jab.targeting;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.HitRobotEvent;
import robocode.RobotStatus;
import jab.module.Module;
import jab.module.Targeting;

import java.util.ArrayList;
import java.util.List;

public class GuessFactorTargeting extends Targeting {

    private List<double[]> guesses;

    public GuessFactorTargeting(Module bot) {
        super(bot);
        guesses = new ArrayList<>();
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        double bulletPower = 1;
        double myEnergy = ((AdvancedRobot) bot.robot).getEnergy();
        double absBearingDeg = e.getBearing() + ((AdvancedRobot) bot.robot).getHeading();
        double latVel = e.getVelocity() * Math.sin(Math.toRadians(e.getHeading() - absBearingDeg));
        double myX = ((AdvancedRobot) bot.robot).getX();
        double myY = ((AdvancedRobot) bot.robot).getY();
        double enemyX = myX + Math.sin(Math.toRadians(absBearingDeg)) * e.getDistance();
        double enemyY = myY + Math.cos(Math.toRadians(absBearingDeg)) * e.getDistance();
        double dist = Math.sqrt(Math.pow(myX - enemyX, 2) + Math.pow(myY - enemyY, 2));
        if (bulletsOnWay == null) {
            bulletsOnWay = new ArrayList<>();
        }
        bulletsOnWay.add(new BulletInfoEnemy(e.getName(), bulletPower, enemyX, enemyY, dist, latVel, e.getHeading()));
        double bestGuessFactor = 1;
        double closestDistance = 50000;
        for (double[] guess : guesses) {
            double gf = guess[0];
            double distance = guess[1];
            if (distance < closestDistance) {
                bestGuessFactor = gf;
                closestDistance = distance;
            }
        }
        double angle = absBearingDeg - 90 - ((AdvancedRobot) bot.robot).getGunHeading();
        ((AdvancedRobot) bot.robot).setTurnGunRightRadians(Utils.normalRelativeAngleRadians(Math.toRadians(angle)));
        ((AdvancedRobot) bot.robot).fire(bulletPower);
        guesses = new ArrayList<>();
    }

    public void onSelectTarget() {}
}