package jab.radar;

import jab.module.Radar;
import robocode.ScannedRobotEvent;

public class FactorLock extends Radar {

    private static final double FACTOR = 3.0;

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double radarTurn = (e.getBearing() * FACTOR);
        setTurnRadarRight(radarTurn);
    }
}