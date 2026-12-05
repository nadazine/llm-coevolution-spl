package jab.targeting;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.util.ArrayList;
import java.util.List;

public class GuessFactorTargeting {

    private List<double[]> shotAngles = new ArrayList<>();
    private double[] guessedFactor = new double[31];
    private int bulletPower;
    private double enemyBearing;
    private double enemySpeed;
    private double enemyHeading;
    private double enemyX;
    private double enemyY;
    private double ourX;
    private double ourY;
    private double deltaTime;
    private int radarTurn;

    public GuessFactorTargeting() {}

    public void updateEnemyData(ScannedRobotEvent e, AdvancedRobot robot) {
        enemyBearing = e.getBearingRadians();
        enemySpeed = e.getVelocity();
        enemyHeading = e.getHeadingRadians();
        enemyX = robot.getX() + Math.sin(enemyBearing) * e.getDistance();
        enemyY = robot.getY() + Math.cos(enemyBearing) * e.getDistance();
        ourX = robot.getX();
        ourY = robot.getY();
        radarTurn = robocode.util.Utils.normalRelativeAngleDegrees(
                enemyBearing - robot.getRadarHeadingRadians());
        robot.setTurnRadarRight(radarTurn);
    }

    public void onScannedRobot(ScannedRobotEvent e, AdvancedRobot robot, double bulletPower) {
        this.bulletPower = (int) bulletPower;
        double enemyXPos = robot.getX() + Math.sin(Math.toRadians(e.getBearing())) * e.getDistance();
        double enemyYPos = robot.getY() + Math.cos(Math.toRadians(e.getBearing())) * e.getDistance();
        enemySpeed = e.getVelocity();
        enemyHeading = e.getHeadingRadians();
        double absBearing = Math.toRadians((robot.getHeading() + e.getBearing()) % 360);
        double lateralVelocity = enemySpeed * Math.sin(enemyHeading - absBearing);

        double time = 0;

        while ((time = distanceToIntercept(enemyXPos, enemyYPos, robot.getX(), robot.getY())) > 0) {
            double offset = lateralVelocity * time;
            if (Math.abs(offset) > enemySpeed * 8) {
                offset = Math.signum(offset) * enemySpeed * 8;
            }
            enemyXPos = robot.getX() + Math.cos(absBearing) * (e.getDistance() + offset);
            enemyYPos = robot.getY() + Math.sin(absBearing) * (e.getDistance() + offset);
        }

        addMatch(bulletPower,
                robocode.util.Utils.normalRelativeAngle(absBearing -
                        Math.atan2(enemyYPos - robot.getY(), enemyXPos - robot.getX())));
        executeGuessFactor(robot);
    }

    public double distanceToIntercept(double x1, double y1, double x2, double y2) {
        double dx = x1 - x2;
        double dy = y1 - y2;
        deltaTime = Math.max(Math.abs(dx) / 8, Math.abs(dy) / 8);

        return deltaTime;
    }

    public void addMatch(int power, double angle) {
        double[] oldFactors = shotAngles.get(shotAngles.size() - 1);
        double[] newFactors = new double[31];

        int index = (int) Math.round(Math.toDegrees(angle) / 11);
        oldFactors[index] ++;

        int i = 25;
        for (double d = oldFactors[index]; i > 0 && d > 0; i--, d -= d / 10) {
            newFactors[index] += d;
        }

        double average = 0;
        for (double aNewFactor : newFactors) {
            average += aNewFactor;
        }
        average /= newFactors.length;

        for (i = 0; i < newFactors.length; i++) {
            newFactors[i] += average * (Math.random() - 0.5);
        }

        shotAngles.add(newFactors);
    }

    public void executeGuessFactor(AdvancedRobot robot) {
        for (int i = 0; i < guessedFactor.length; i++) {
            guessedFactor[i] = shotAngles.get(shotAngles.size() - 1)[i];
        }

        int guessFactor = mostLikelyFactor();
        double gf = ((double) guessFactor - 15) / 10;
        double absBearing = Math.toRadians((robot.getHeading() + enemyBearing) % 360);
        double bulletVelocity = 20 - 3 * bulletPower;
        double aim = absBearing + gf * enemyHeading;

        robot.setTurnGunRightRadians(robocode.util.Utils.normalRelativeAngle(aim - robot.getGunHeadingRadians()));
        robot.setFire(bulletPower);
    }

    public int mostLikelyFactor() {
        double max = 0;
        int guessFactor = 0;

        for (int i = 0; i < guessedFactor.length; i++) {
            if (guessedFactor[i] > max) {
                max = guessedFactor[i];
                guessFactor = i;
            }
        }
        return guessFactor;
    }
}