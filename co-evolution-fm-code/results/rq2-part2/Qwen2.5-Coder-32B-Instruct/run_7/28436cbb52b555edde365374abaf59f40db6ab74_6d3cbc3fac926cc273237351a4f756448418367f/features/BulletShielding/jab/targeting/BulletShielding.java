package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class BulletShielding extends Targeting {

    public BulletShielding(Module bot) {
        super(bot);
    }

    public void target() {
        // Implement bullet shielding logic here
        System.out.println("Bullet Shielding");
    }

}