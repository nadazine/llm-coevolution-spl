// Newly added class
package jab;

class PowerAccordingToEnergyGun extends Gun {
    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }
    
    public void setPower() {
        double energy = bot.energy;
        if (energy < 50) {
            bot.power = 1;
        } else if (energy < 100) {
            bot.power = 2;
        } else {
            bot.power = 3;
        }
    }
}