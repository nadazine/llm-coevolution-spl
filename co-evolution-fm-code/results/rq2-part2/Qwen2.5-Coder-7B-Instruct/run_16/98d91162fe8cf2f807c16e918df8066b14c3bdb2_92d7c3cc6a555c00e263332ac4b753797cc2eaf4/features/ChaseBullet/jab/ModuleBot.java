// Newly added class
package jab;

class ChaseBullet extends Gun {
    public ChaseBullet(Module bot) {
        super(bot);
    }
    
    public void fire() {
        if (bot.closestBullet != null) {
            bot.fireTowards(bot.closestBullet.direction);
        }
    }
}