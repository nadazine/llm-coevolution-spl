// Newly added class
package jab;

class DistancePowerGun extends Gun {
    public DistancePowerGun(Module bot) {
        super(bot);
    }
    
    public void setPower() {
        double distance = bot.enemy.distance;
        if (distance < 100) {
            bot.power = 1;
        } else if (distance < 200) {
            bot.power = 2;
        } else {
            bot.power = 3;
        }
    }
}