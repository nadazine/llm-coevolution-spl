// Newly added class
package jab;

class PowerAccordingToEnemyEnergyGun extends Gun {
    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }
    
    public void setPower() {
        double energy = bot.enemy.energy;
        if (energy < 50) {
            bot.power = 1;
        } else if (energy < 100) {
            bot.power = 2;
        } else {
            bot.power = 3;
        }
    }
}