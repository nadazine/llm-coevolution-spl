package jab.module;

/**
 * This class represents the Bullet Shielding feature
 */
public class BulletShielding {

    private Module module;

    public BulletShielding(Module module) {
        this.module = module;

    }

    public void shield() {
        double shieldAngle = Math.atan2(module.getEnemy().getY()-module.getBotsInfo().get().getY(), module.getEnemy().getX()-module.getBotsInfo().get().getX());
        module.getModule().getShields().deploy(shieldAngle);
    }
}