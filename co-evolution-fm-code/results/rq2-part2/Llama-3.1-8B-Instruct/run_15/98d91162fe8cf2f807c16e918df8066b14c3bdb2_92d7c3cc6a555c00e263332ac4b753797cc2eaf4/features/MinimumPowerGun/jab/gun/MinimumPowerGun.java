package jab.gun;

public class MinimumPowerGun implements Gun {

    @Override
    public void fire(BulletInfo bulletInfo) {
        bulletInfo.power = 10;
    }
}