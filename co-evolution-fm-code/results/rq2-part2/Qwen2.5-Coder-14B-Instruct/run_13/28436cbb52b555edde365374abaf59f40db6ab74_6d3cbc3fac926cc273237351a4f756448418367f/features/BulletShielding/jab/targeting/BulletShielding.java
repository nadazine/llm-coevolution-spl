package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class BulletShielding implements Targeting {

    private Module bot;

    public BulletShielding(Module bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implementation for Bullet Shielding
    }
}