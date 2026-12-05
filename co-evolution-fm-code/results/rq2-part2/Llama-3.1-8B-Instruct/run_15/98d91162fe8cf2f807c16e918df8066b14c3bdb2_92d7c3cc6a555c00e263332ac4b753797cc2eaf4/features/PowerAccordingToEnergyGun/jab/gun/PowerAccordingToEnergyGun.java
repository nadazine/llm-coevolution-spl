package jab.gun;

public class PowerAccordingToEnergyGun implements Gun {

    @Override
    public void fire(BulletInfo bulletInfo) {
        bulletInfo.power = (int) (bot.energy / bulletInfo.energy);
    }
}