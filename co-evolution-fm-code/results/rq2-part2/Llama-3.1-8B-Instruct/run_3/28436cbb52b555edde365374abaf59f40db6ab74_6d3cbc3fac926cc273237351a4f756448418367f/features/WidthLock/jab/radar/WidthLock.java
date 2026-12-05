package jab.radar;
import robocode.util.Constants;

public class WidthLock extends Radar {

    public WidthLock(Module module) {
        super(module);
    }

    public void lock() {
        double angle = module.getModule().getLights().getLight().getAngle() - (Math.PI / 2);
        module.getModule().getLights().setTurnPackage((angle - module.getModule().getGuns().getGun().getAngle()) / TURN_RATE);
    }
}