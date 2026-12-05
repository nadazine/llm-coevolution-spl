package jab.radar;
import robocode.util.Constants;

public class SpinningRadar extends Radar {

    public SpinningRadar(Module module) {
        super(module);
    }

    public void spin() {
        double angle = module.getModule().getGuns().getGun().getAngle() + (Math.PI / 2);
        module.getModule().getLights().setTurnPackage((angle - module.getModule().getGuns().getGun().getAngle()) / TURN_RATE);
    }
}