package jab.gun;

public class PowerAccordingToEnemyEnergyGun implements Gun {

    @Override
    public void fire(BulletInfo bulletInfo) {
        bulletInfo.power = (int) (bot.enemy.energy / bulletInfo.energy);
    }
}