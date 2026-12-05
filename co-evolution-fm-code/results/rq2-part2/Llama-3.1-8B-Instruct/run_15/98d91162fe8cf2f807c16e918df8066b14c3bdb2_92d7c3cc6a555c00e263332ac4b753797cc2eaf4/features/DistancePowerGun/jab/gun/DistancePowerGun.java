package jab.gun;

public class DistancePowerGun implements Gun {

    @Override
    public void fire(BulletInfo bulletInfo) {
        bulletInfo.power = (int) (100 / bulletInfo.distance);
    }
}