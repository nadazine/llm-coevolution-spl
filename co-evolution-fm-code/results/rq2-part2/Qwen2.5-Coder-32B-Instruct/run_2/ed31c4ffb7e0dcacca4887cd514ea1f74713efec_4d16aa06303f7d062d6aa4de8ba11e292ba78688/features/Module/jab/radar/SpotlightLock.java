package jab.radar;

import jab.module.Radar;
import robocode.ScannedRobotEvent;

public class SpotlightLock extends Radar {

    private static final double SPOTLIGHT_WIDTH = 20.0;

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double turnAmount = e.getBearing() - (SPOTLIGHT_WIDTH / 2);
        setTurnRadarRight(turnAmount);
    }
}