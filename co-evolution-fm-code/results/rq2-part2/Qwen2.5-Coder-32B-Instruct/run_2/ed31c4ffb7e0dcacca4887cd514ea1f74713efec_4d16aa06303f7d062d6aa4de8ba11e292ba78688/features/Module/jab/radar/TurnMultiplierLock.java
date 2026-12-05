package jab.radar;

import jab.module.Radar;
import robocode.ScannedRobotEvent;

public class TurnMultiplierLock extends Radar {

    private static final double TURN_MULTIPLIER = 2.0;

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double turnAmount = e.getBearing() * TURN_MULTIPLIER;
        setTurnRadarRight(turnAmount);
    }
}