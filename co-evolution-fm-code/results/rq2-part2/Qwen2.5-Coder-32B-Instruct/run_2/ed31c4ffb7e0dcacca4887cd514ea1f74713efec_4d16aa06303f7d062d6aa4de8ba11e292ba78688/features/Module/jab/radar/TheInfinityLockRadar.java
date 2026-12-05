package jab.radar;

import jab.module.Radar;
import robocode.ScannedRobotEvent;

public class TheInfinityLockRadar extends Radar {

    public TheInfinityLockRadar() {
        super();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        setTurnRadarRight(Double.POSITIVE_INFINITY);
    }
}