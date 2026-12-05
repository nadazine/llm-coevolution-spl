package jab.radar;

import jab.module.Module;
import robocode.ScannedRobotEvent;

public class WidthLock extends Radar {

    public WidthLock(Module bot) {
        super(bot);
    }

    @Override
    protected void radar() {
        // Implementation for WidthLock
        lockAt(bearing);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        super.onScannedRobot(e);
    }
}