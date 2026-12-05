package jab.module;

/**
 * This class represents the Random Targeting feature
 */
public class RandomTargeting {

    private Module module;

    public RandomTargeting(Module module) {
        this.module = module;

    }

    public void target() {
        double angle = Math.toRadians((Math.random()*360));
        module.getModule().getGuns().fire(1, angle);
    }
}