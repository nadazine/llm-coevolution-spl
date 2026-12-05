package jab.radar;

import jab.module.Module;
import robocode.ScannedRobotEvent;

public class LazyLock extends Radar {

    public LazyLock(Module bot) {
        super(bot);
    }

    @Override
    protected void radar() {
        // Implementation for LazyLock
        turnRadarLeft(1);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        super.onScannedRobot(e);
        lockAt(bearing);
    }
}