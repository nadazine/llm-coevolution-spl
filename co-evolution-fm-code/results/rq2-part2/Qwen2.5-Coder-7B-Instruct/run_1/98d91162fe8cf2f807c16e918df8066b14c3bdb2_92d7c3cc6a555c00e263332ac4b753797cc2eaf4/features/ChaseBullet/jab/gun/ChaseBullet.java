package jab.gun;

import jab.module.Module;
import jab.module.Gun;

public class ChaseBullet implements Gun {
    private Module bot;

    public ChaseBullet(Module bot) {
        this.bot = bot;
    }

    @Override
    public void fire() {
        // Implement logic to chase and fire at bullets
    }
}