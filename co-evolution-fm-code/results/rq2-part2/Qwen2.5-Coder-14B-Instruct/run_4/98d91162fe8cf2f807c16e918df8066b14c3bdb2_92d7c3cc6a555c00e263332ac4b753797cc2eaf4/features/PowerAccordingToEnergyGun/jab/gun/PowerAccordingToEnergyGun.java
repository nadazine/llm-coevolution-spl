package jab.gun;

public class PowerAccordingToEnergyGun extends Gun {

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    public int getPower() {
        // Calculate power based on bot's energy
        return power;
    }

}