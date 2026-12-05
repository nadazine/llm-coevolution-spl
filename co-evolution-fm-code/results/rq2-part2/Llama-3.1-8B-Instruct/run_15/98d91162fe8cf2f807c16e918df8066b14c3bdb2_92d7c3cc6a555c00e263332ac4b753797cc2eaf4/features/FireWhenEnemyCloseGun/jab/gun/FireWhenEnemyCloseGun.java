package jab.gun;

public class FireWhenEnemyCloseGun implements Gun {

    @Override
    public void fire(BulletInfo bulletInfo) {
        if (bulletInfo.distance < 100) {
            // fire when the bullet is close to the enemy
        }
    }
}