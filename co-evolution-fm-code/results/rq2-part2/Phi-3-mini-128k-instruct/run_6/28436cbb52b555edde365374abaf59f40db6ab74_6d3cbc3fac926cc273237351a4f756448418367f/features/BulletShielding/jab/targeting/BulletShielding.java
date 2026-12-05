package jab.targeting;

import jab.module.Module;
import jab.radar.Radar;
import jab.targeting.Targeting;

public class BulletShielding extends Targeting {
    private Module module;
    private int numBullets;

    public BulletShielding(Module module, int numBullets) {
        this.module = module;
        this.numBullets = numBullets;
    }

    @Override
    public void collectBullets() {
        // Bullet shielding logic that collects bullets and shields gun
    }

    @Override
    public void fire() {
        // Firing logic for bullets implemented in the module
    }
}