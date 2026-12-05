package jab.radar;

import jab.module.Radar;
import robocode.ScannedRobotEvent;

public class LazyLock extends Radar {

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double turnAmount = e.getBearing() / 10.0; // Adjust sensitivity as needed
        setTurnRadarRight(turnAmount);
    }
}