package jab.radar;

import jab.module.Module;
import robocode.ScannedRobotEvent;

public class SpotlightLock extends Radar {

    public SpotlightLock(Module bot) {
        super(bot);
    }

    @Override
    protected void radar() {
        // Implementation for SpotlightLock
        lockAt(bearing);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        super.onScannedRobot(e);
    }
}