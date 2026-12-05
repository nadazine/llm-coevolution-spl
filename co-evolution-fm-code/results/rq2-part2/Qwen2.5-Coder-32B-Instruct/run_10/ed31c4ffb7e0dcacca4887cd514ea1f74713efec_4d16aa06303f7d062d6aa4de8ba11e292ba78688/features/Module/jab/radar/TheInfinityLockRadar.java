package jab.radar;

import jab.module.Module;
import robocode.ScannedRobotEvent;

public class TheInfinityLockRadar extends Radar {

    public TheInfinityLockRadar(Module bot) {
        super(bot);
    }

    @Override
    protected void radar() {
        // Implementation for TheInfinityLockRadar
        while (true) {
            lockAt(bearing);
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        super.onScannedRobot(e);
    }
}