package jab.radar;

import jab.module.Module;
import robocode.ScannedRobotEvent;

public class FactorLock extends Radar {

    public FactorLock(Module bot) {
        super(bot);
    }

    @Override
    protected void radar() {
        // Implementation for FactorLock
        lockAt(bearing * 0.5);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        super.onScannedRobot(e);
    }
}