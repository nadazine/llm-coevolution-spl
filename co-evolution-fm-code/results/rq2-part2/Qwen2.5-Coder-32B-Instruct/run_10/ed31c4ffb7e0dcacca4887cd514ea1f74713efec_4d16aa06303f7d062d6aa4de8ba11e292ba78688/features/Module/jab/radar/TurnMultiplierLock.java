package jab.radar;

import jab.module.Module;
import robocode.ScannedRobotEvent;

public class TurnMultiplierLock extends Radar {

    public TurnMultiplierLock(Module bot) {
        super(bot);
    }

    @Override
    protected void radar() {
        // Implementation for TurnMultiplierLock
        lockAt(bearing * 2);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        super.onScannedRobot(e);
    }
}