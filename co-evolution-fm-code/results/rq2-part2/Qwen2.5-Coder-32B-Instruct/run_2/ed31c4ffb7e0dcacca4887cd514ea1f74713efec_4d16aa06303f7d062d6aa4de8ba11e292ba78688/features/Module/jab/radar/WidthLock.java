package jab.radar;

import jab.module.Radar;
import robocode.ScannedRobotEvent;

public class WidthLock extends Radar {

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double radarTurn = 180 - e.getBearing();
        setTurnRadarRight(radarTurn);
    }
}