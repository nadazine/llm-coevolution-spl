package jab.gun;

public class PowerAccordingToEnergyGun extends Gun {
    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        setPower(bot.energy);
        super.fire();
    }
}