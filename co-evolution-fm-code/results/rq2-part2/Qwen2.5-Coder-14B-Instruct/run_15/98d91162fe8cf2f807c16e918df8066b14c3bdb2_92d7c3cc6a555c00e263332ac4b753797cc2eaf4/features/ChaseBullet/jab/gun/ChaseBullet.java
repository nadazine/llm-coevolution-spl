package jab.gun;

import jab.module.BulletInfo;
import jab.module.Gun;

public class ChaseBullet extends Gun {

    public ChaseBullet() {
        // Initialization for ChaseBullet
    }

    public boolean shouldChase(BulletInfo bullet) {
        // Logic to determine if the bullet should be chased
        return false;
    }

}