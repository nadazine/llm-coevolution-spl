package jab.gun;

import jab.module.Module;
import jab.module.Gun;

public class FireWhenEnemyCloseGun implements Gun {
    private Module bot;

    public FireWhenEnemyCloseGun(Module bot) {
        this.bot = bot;
    }

    @Override
    public void fire() {
        // Implement logic to fire when enemy is close
    }
}