package jab.targeting;

import jab.module.Gun;
import jab.module.Module;
import jab.module.Targeting;

public class BulletShielding extends Targeting {

    private Gun gun;

    public BulletShielding(Module bot) {
        super(bot);
        this.gun = bot.getGun();
    }

    public void target() {
        // Implement bullet shielding logic using Gun
    }

}