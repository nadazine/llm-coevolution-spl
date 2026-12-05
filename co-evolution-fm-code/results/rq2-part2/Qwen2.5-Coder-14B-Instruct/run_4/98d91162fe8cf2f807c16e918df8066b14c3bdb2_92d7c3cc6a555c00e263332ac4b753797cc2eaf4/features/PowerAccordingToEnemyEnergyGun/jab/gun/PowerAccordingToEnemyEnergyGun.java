package jab.gun;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    public int getPower() {
        // Calculate power based on enemy's energy
        return power;
    }

}