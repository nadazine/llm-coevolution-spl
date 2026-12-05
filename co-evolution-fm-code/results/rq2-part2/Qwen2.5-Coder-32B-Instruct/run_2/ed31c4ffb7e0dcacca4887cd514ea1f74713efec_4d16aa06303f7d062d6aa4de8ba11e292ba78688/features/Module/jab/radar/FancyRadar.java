package jab.radar;

import jab.module.Radar;
import robocode.ScannedRobotEvent;
import robocode.util.Utils;

public class FancyRadar extends Radar {

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double radarTurn = Utils.normalRelativeAngleDegrees(e.getBearing() - getHeading());
        setTurnRadarRight(radarTurn);
    }
}