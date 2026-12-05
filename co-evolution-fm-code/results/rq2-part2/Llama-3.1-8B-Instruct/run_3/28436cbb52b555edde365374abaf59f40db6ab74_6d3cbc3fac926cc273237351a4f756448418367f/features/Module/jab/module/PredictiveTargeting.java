package jab.module;
import robocode.util.Constants;

/**
 * This class represents the Predictive Targeting feature
 */
public class PredictiveTargeting {

    private Module module;

    public PredictiveTargeting(Module module) {
        this.module = module;

    }

    public void target() {
        double angle = Math.atan2(module.getEnemy().getY()-module.getBotsInfo().get().getY(), module.getEnemy().getX()-module.getBotsInfo().get().getX());
        module.getModule().getGuns().fire(1, angle);
    }
}