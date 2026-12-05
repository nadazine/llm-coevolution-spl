// Newly added class
package jab;

class FireWhenEnemyCloseGun extends Gun {
    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }
    
    public void fire() {
        if (bot.enemy.distance < 60) {
            // Fire the gun
        }
    }
}