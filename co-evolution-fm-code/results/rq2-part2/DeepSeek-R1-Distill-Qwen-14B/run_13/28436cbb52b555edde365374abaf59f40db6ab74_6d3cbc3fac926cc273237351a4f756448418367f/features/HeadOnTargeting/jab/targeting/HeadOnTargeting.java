package jab.targeting;

public class HeadOnTargeting extends Targeting {
    public HeadOnTargeting(Module bot) {
        super(bot);
    }

    public void aim() {
        double enemyX = bot.enemy.x;
        double enemyY = bot.enemy.y;
        double botX = bot.x;
        double botY = bot.y;
        // Implementation for head-on targeting logic
    }
}