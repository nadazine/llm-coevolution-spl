package jab.radar;

import jab.module.Module;
import robocode.ScannedRobotEvent;

public class FancyRadar extends Radar {

    public FancyRadar(Module bot) {
        super(bot);
    }

    @Override
    protected void radar() {
        // Implementation for FancyRadar
        lockAt(bearing + 10);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        super.onScannedRobot(e);
    }
}