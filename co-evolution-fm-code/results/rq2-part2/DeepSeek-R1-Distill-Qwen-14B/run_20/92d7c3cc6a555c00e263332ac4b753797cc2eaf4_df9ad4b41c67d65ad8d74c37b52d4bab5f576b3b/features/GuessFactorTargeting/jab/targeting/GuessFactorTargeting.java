package jab.targeting;
import jab.module.Module;

public class GuessFactorTargeting extends Targeting {
    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void calculateTarget() {
        // Implementation details for GuessFactorTargeting
        // This is a placeholder implementation
        target = bot.enemyBot;
    }
}