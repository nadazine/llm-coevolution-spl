package jab.radar;
import robocode.util.Constants;

/**
 * This class represents the Infinity Lock Radar feature
 */
public class TheInfinityLockRadar extends Radar {

    public TheInfinityLockRadar(Module module) {
        super(module);
    }

    public void lock() {
        Double angle = Double.POSITIVE_INFINITY;
        module.getLights().lock(angle);
    }
}