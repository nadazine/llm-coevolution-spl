// Newly added class
package jab;

class MinimumPowerGun extends Gun {
    public MinimumPowerGun(Module bot) {
        super(bot);
    }
    
    public void setPower() {
        bot.power = 1;
    }
}